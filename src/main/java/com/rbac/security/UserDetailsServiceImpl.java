package com.rbac.security;

import com.rbac.entity.User;
import com.rbac.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;

    // 👇 注入 RedisTemplate (配置已经在 RedisConfig.java 里写好了)
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("===== UserDetailsServiceImpl 查询用户：" + username);

        User user = userService.lambdaQuery()
                .eq(User::getUsername, username)
                .one();

        if (user == null) {
            System.out.println("===== 用户不存在：" + username);
            throw new UsernameNotFoundException("用户名不存在");
        }
        System.out.println("===== 查询到用户：" + user.getUsername() + "，数据库密码：" + user.getPassword());

        // ====================== 核心：Redis 缓存权限逻辑 ======================
        String redisKey = "user:permission:" + user.getId(); // 定义缓存key
        List<String> perms;

        // 1. 先从 Redis 取
        if (Boolean.TRUE.equals(redisTemplate.hasKey(redisKey))) {
            perms = (List<String>) redisTemplate.opsForValue().get(redisKey);
            System.out.println("===== 从 Redis 读取权限：" + perms);
        } else {
            // 2. Redis 没有，查数据库
            perms = userService.selectPermsByUserId(user.getId());
            System.out.println("===== 从数据库读取权限：" + perms);

            // 3. 存入 Redis，有效期 1 小时 (这里补全了代码)
            if (perms == null) {
                perms = new ArrayList<>();
            }
            redisTemplate.opsForValue().set(redisKey, perms, 1, TimeUnit.HOURS);
        }
        // ====================================================================

        List<GrantedAuthority> authorities = perms.stream()
                .filter(perm -> perm != null && !perm.isEmpty())
                .map(perm -> {
                    // 把 user:list 转为 /user/list 格式，解决403
                    if (perm.contains(":")) {
                        return "/" + perm.replace(":", "/");
                    }
                    return perm;
                })
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());

        // 注意：这里你原来的代码直接写死了 123456 进行比对，
        // 虽然能跑，但建议删掉，Security 会自动帮你加密比对
        // boolean passwordMatch = passwordEncoder.matches("123456", user.getPassword());
        // System.out.println("===== 明文123456 vs 数据库密码：" + passwordMatch);

        return new LoginUser(user, authorities);
    }
}
package com.rbac.controller;

import com.rbac.common.Result;
import com.rbac.entity.User;
import com.rbac.service.UserService;
import com.rbac.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    // ====================== 注入 Redis ======================
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    // ====================== 测试 Redis 接口 ======================
    @GetMapping("/testRedis")
    public Result<String> testRedis() {
        // 存值
        redisTemplate.opsForValue().set("testKey", "我是Redis里的值");
        // 取值
        String value = (String) redisTemplate.opsForValue().get("testKey");
        return Result.success("Redis 正常工作：" + value);
    }
    // ====================== 刷新用户权限缓存（企业必备功能） ======================
    @PostMapping("/refreshUserPerms")
    public Result<String> refreshUserPerms(@RequestBody Map<String, Long> params) {
        Long userId = params.get("userId");
        if (userId == null) {
            return Result.error("用户ID不能为空");
        }

        // 👇 删除 Redis 里该用户的权限缓存（核心）
        String redisKey = "user:permission:" + userId;
        redisTemplate.delete(redisKey);

        return Result.success("权限缓存已刷新，下次登录加载最新权限！");
    }

    /**
     * 登录接口
     */
    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody LoginDTO loginDTO) {
        if (loginDTO.getUsername() == null || loginDTO.getUsername().isEmpty()) {
            return Result.error("用户名不能为空");
        }
        if (loginDTO.getPassword() == null || loginDTO.getPassword().isEmpty()) {
            return Result.error("密码不能为空");
        }

        try {
            System.out.println("===== 登录参数：username=" + loginDTO.getUsername() + ", password=" + loginDTO.getPassword());

            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(loginDTO.getUsername(), loginDTO.getPassword());
            authenticationManager.authenticate(authToken);

            UserDetails userDetails = userDetailsService.loadUserByUsername(loginDTO.getUsername());
            System.out.println("===== 认证成功，用户详情：" + userDetails.getUsername());

            String token = jwtUtil.generateToken(userDetails);
            System.out.println("===== 生成Token：" + token);

            User user = userService.getByUsername(loginDTO.getUsername());
            if (user == null) {
                return Result.error("用户信息查询失败");
            }
            user.setPassword(null);

            Map<String, String> result = new HashMap<>();
            result.put("token", token);
            result.put("username", user.getUsername());
            result.put("nickname", user.getNickname());

            return Result.success(result);

        } catch (BadCredentialsException e) {
            System.out.println("===== 认证失败：" + e.getMessage());
            return Result.error("用户名或密码错误");
        } catch (Exception e) {
            System.out.println("===== 登录接口异常：" + e.getMessage());
            e.printStackTrace();
            return Result.error("系统异常：" + e.getMessage());
        }
    }
}
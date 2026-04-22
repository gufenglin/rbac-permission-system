package com.rbac.controller;

import com.rbac.common.Result;
import com.rbac.entity.User;
import com.rbac.service.UserService;
import com.rbac.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // 👇 关键：注入 JwtUtil 实例
    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 获取当前登录用户信息（从Token解析）
     */
    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestHeader("Authorization") String token) {
        // 1. 去掉 Bearer 前缀
        String realToken = token.replace("Bearer ", "");

        // 2. 从Token解析用户名（✅正确：用实例调用非静态方法）
        String username = jwtUtil.extractUsername(realToken);

        // 3. 根据用户名查数据库
        User user = userService.getByUsername(username);

        // 4. 隐藏密码，安全返回
        user.setPassword(null);

        return Result.success(user);
    }

    /**
     * 获取用户列表（需要 user:list 权限才能访问）
     * 新增接口 + 权限注解，用于测试 Token 有效性和权限校验
     */
    @PreAuthorize("hasAuthority('user:list')") // 核心：校验用户是否有 user:list 权限
    @GetMapping("/list")
    public Result<List<User>> getUserList() {
        // 查询所有用户（使用 MyBatis-Plus 的 list 方法，适配大部分项目）
        List<User> userList = userService.list();

        // 隐藏所有用户的密码，保证数据安全
        userList.forEach(user -> user.setPassword(null));

        return Result.success(userList);
    }
}
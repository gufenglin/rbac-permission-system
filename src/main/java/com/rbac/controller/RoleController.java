package com.rbac.controller;

import com.rbac.common.Result;
import com.rbac.entity.Role;
import com.rbac.service.RoleService;
import com.rbac.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 获取当前用户的角色列表（真实业务版）
     */
    @GetMapping("/list")
    public Result<List<Role>> getRoleList(@RequestHeader("Authorization") String token) {
        // 1. 解析 Token 获取用户名
        String realToken = token.replace("Bearer ", "");
        String username = jwtUtil.extractUsername(realToken);

        // 2. 根据用户名查询角色列表（这里可以按你的业务逻辑修改）
        // 示例：直接查询所有角色，或者根据用户ID关联查询
        List<Role> roleList = roleService.list();

        return Result.success(roleList);
    }
}
package com.rbac.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rbac.entity.Role;
import com.rbac.mapper.RoleMapper;
import com.rbac.service.RoleService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Override
    public List<Role> getRolesByUserId(Long userId) {
        // 这里先返回所有角色，你后面可以改成根据用户ID查
        return list();
    }
}
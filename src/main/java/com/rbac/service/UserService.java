package com.rbac.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.rbac.entity.User;
import java.util.List;

public interface UserService extends IService<User> {

    List<String> selectPermsByUserId(Long userId);

    // 👇 新增：根据用户名查询用户
    User getByUsername(String username);
}
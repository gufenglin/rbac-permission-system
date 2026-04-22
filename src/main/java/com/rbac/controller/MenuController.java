package com.rbac.controller;

import com.rbac.common.Result;
import com.rbac.entity.Menu;
import com.rbac.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    /**
     * 获取菜单列表（真实业务版）
     */
    @GetMapping("/list")
    public Result<List<Menu>> getMenuList() {
        List<Menu> menuList = menuService.list();
        return Result.success(menuList);
    }
}
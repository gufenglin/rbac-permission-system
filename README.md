# RBAC 权限管理系统

## 📌 项目简介
本项目是一个基于 SpringBoot3 的企业级 RBAC（基于角色的访问控制）权限管理系统，实现了用户、角色、菜单、权限的完整管理流程，支持 JWT 认证和 Redis 缓存，适用于后台管理系统的权限模块开发。

## 🛠️ 技术栈
- 后端：SpringBoot3 + SpringSecurity + MyBatis-Plus
- 数据库：MySQL
- 缓存：Redis
- 认证：JWT（JSON Web Token）
- 工具：Maven

## ✨ 核心功能
- 用户管理：用户的增删改查、状态启用/禁用
- 角色管理：角色维护、角色与菜单/权限的关联
- 菜单管理：菜单层级维护、权限标识配置
- 权限控制：基于角色的动态权限控制，接口级权限校验
- 登录认证：JWT 令牌登录、自动续期、登出失效
- 缓存优化：使用 Redis 缓存用户权限信息，提升系统性能

## 🚀 快速启动
1.  克隆项目
```bash
git clone https://github.com/gufenglin/rbac-permission-system.git
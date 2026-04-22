package com.rbac; // 包名和启动类一致

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

// 临时生成 BCrypt 加密串的测试类
public class TestPassword {
    public static void main(String[] args) {
        // 创建 BCrypt 加密器（和项目里用的是同一个）
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        // 生成明文 123456 对应的加密串
        String encodedPassword = encoder.encode("123456");
        // 打印到控制台，复制这个串去更新数据库
        System.out.println("123456 对应的正确 BCrypt 加密串：");
        System.out.println(encodedPassword);
    }
}
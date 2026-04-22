package com.rbac;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.rbac.mapper")
public class RbacPermissionSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(RbacPermissionSystemApplication.class, args);
    }

}

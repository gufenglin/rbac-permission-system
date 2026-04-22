package com.rbac.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 捕获所有异常
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        log.error("系统异常：", e);
        return Result.error("系统异常，请联系管理员");
    }

    // 认证失败（账号密码错误）
    @ExceptionHandler(BadCredentialsException.class)
    public Result<?> handleBadCredentials() {
        return Result.error("用户名或密码错误");
    }

    // 权限不足
    @ExceptionHandler(AccessDeniedException.class)
    public Result<?> handleAccessDenied() {
        return Result.error("没有权限访问");
    }
}
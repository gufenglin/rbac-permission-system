package com.rbac.security;

import com.rbac.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginUser implements UserDetails {

    private User user;
    private Collection<? extends GrantedAuthority> authorities;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // 空值防御：权限为空时返回空列表，避免NPE
        return authorities == null ? java.util.Collections.emptyList() : authorities;
    }

    @Override
    public String getPassword() {
        // 空值防御：user为null时返回空字符串（Security 会判定密码不匹配，比抛异常更友好）
        return user == null ? "" : user.getPassword();
    }

    @Override
    public String getUsername() {
        // 空值防御：user为null时返回空字符串
        return user == null ? "" : user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        // 空值防御：user为null时返回false（禁用）
        return user != null && user.getStatus() == 1;
    }
}
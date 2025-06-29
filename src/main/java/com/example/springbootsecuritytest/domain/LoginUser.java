package com.example.springbootsecuritytest.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 实现 UserDetails 接口的用户信息封装类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "@class")
@JsonIgnoreProperties(ignoreUnknown = true)
public class LoginUser implements UserDetails, Serializable {

    private static final long serialVersionUID = 1L;

    private User user;

    private List<String> permissions;

    // 添加 enabled 属性解决序列化问题
    private boolean enabled = true;

    //定义权限集合,序列化的时候忽略这个（防止报错）
    @JsonIgnore
    private List<SimpleGrantedAuthority> authorities;

    // 显式添加字段 Jackson 才能识别
    private String username;
    private String password;

    public LoginUser(User user, List<String> permissions) {
        this.user = user;
        this.enabled = true;
        this.permissions = permissions;
        this.username = user.getUserName();
        this.password = user.getPassword();
    }

    public LoginUser(User user) {
        this.user = user;
        this.enabled = true;
        this.username = user.getUserName();
        this.password = user.getPassword();
    }

    //获取权限信息
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //把permissions中String类型的权限信息封装成SimpleGrantedAuthority对象
        if (authorities != null) {
            return authorities;
        }
        authorities = permissions.stream().map(new Function<String, SimpleGrantedAuthority>() {
            @Override
            public SimpleGrantedAuthority apply(String s) {
                SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority(s);
                return simpleGrantedAuthority;
            }
        }).collect(Collectors.toList());
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUserName();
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
        return enabled; // 返回实际的 enabled 属性值
    }
}


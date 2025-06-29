package com.example.springbootsecuritytest.service.impl;

import com.example.springbootsecuritytest.domain.LoginUser;
import com.example.springbootsecuritytest.mapper.MenuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.springbootsecuritytest.mapper.UserMapper;
import com.example.springbootsecuritytest.domain.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 这是一个UserDetailsService接口的实现类，也是魔改的重要一环
 * 弃用默认的InMemoryUserDetailsManager实现（因为这个是从内存中去查数据）
 * 改用:新的实现，使访问自己的数据库
 * 根据 用户名 去查询对应 用户 和 权限信息---->封装成UserDetails对象返回
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MenuMapper menuMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //查询用户信息
        User user = userMapper.queryUserById(username);   //查数据库表，返回User对象
        //如果没有查询到用户就抛出异常
        if (Objects.isNull(user)) {
            throw new RuntimeException("用户名或密码错误");
        }

        //从数据库中查询对应的权限信息
        //把数据封装成UserDetails接口的实现类对象返回
        List<String> permsList = menuMapper.selectPermsByUserId(user.getId());
        return new LoginUser(user, permsList);
    }
}

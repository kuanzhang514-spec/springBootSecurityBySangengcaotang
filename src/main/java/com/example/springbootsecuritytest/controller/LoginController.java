package com.example.springbootsecuritytest.controller;

import com.example.springbootsecuritytest.domain.ResponseResult;
import com.example.springbootsecuritytest.domain.User;
import com.example.springbootsecuritytest.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 为了替换 **UsernamePasswordAuthenticationFilter** 过滤器
 * 这也是魔改中重要的一环
 */
@RestController
@RequestMapping("/user")
@Slf4j
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public ResponseResult<Object> login(@RequestBody User user) {
        log.info("登录的Controller:{}", user);
        //登录
        return loginService.login(user);
    }

    @GetMapping("/logout")
    public ResponseResult<String> logout() {
        log.info("退出登录的Controller");
        return loginService.logout();
    }

}

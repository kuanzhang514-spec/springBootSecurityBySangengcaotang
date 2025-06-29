package com.example.springbootsecuritytest.handler;

import com.alibaba.fastjson.JSON;
import com.example.springbootsecuritytest.domain.ResponseResult;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import com.example.springbootsecuritytest.utils.WebUtils;

import java.io.IOException;

/**
 * 认证过程中出现的异常会被封装成AuthenticationException，
 * 调用AuthenticationEntryPoint对象的方法进行异常处理。
 */
@Component
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException, ServletException {
        ResponseResult<String> result = ResponseResult.error(HttpStatus.UNAUTHORIZED.value(), "用户名认证失败请重新登录");
        String json = JSON.toJSONString(result);
        //处理异常
        WebUtils.renderString(response, json);
    }

}

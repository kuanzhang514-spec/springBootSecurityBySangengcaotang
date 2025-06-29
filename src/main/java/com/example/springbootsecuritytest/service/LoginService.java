package com.example.springbootsecuritytest.service;

import com.example.springbootsecuritytest.domain.ResponseResult;
import com.example.springbootsecuritytest.domain.User;

public interface LoginService {

    public ResponseResult<Object> login(User user);

    public ResponseResult<String> logout();

}

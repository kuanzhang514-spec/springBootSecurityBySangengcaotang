package com.example.springbootsecuritytest.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.example.springbootsecuritytest.domain.User;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface UserMapper {

    public User queryUserById(@Param("userName") String userName);

}

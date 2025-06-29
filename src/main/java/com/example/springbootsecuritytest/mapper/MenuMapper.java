package com.example.springbootsecuritytest.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MenuMapper {

    /**
     * 根据User的id查询权限字符串信息
     *
     * @param id
     * @return
     */
    List<String> selectPermsByUserId(@Param("id") Long id);
}

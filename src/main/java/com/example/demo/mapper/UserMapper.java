package com.example.demo.mapper;

import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    User findById(@Param("id") String id);

    int insert(User user);

    int updatePassword(User user);

    int deleteById(@Param("id") String id);
}
package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    User findByUsername(@Param("username") String username);
    User findByEmail(@Param("email") String email);
    User findByPhone(@Param("phone") String phone);
    void insert(User user);
    void update(User user);
    User findById(@Param("id") Long id);
    List<User> findAll();
    List<User> search(@Param("keyword") String keyword);
    void updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
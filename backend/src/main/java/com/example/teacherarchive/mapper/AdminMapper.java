package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AdminMapper {
    Admin findByUsername(@Param("username") String username);
    void insert(Admin admin);
    void update(Admin admin);
    Admin findById(@Param("id") Long id);
    List<Admin> findAll();
}
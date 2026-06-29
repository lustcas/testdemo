package com.example.teacherarchive.service;

import com.example.teacherarchive.dto.request.LoginRequest;
import com.example.teacherarchive.dto.request.RegisterRequest;
import com.example.teacherarchive.entity.User;

import java.util.List;

public interface UserService {
    User register(RegisterRequest request);
    User login(LoginRequest request);
    User findById(Long id);
    User findByUsername(String username);
    void update(User user);
    List<User> findAll();
    List<User> search(String keyword);
    void updateStatus(Long id, Integer status);
}
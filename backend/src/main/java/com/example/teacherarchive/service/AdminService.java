package com.example.teacherarchive.service;

import com.example.teacherarchive.dto.request.LoginRequest;
import com.example.teacherarchive.entity.Admin;

import java.util.List;

public interface AdminService {
    Admin login(LoginRequest request);
    Admin findById(Long id);
    Admin findByUsername(String username);
    List<Admin> findAll();
}
package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OperationLog {
    private Long id;
    private Long userId;
    private String username;
    private String userType;  // admin 或 user
    private String operation;  // 操作类型：login, logout, add, edit, delete, export 等
    private String module;     // 模块：teacher, department, title, education, user
    private String description; // 操作描述
    private String ipAddress;  // IP地址
    private LocalDateTime createTime;
}
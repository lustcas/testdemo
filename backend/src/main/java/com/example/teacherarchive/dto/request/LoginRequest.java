package com.example.teacherarchive.dto.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
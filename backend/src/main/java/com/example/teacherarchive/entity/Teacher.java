package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Teacher {
    private Long id;
    private String teacherNo;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private String photoUrl;
    private Long departmentId;
    private Long titleId;
    private Long educationId;
    private String major;
    private String researchDirection;
    private String email;
    private String phone;
    private String address;
    private LocalDate entryDate;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // 导出时使用的关联字段（不映射到数据库）
    private String departmentName;
    private String titleName;
    private String educationName;
}
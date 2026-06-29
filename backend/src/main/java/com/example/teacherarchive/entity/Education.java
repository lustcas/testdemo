package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Education {
    private Long id;
    private String name;
    private Integer sortOrder;
    private Integer status;
    private LocalDateTime createTime;
}
package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Title {
    private Long id;
    private String name;
    private Integer level;
    private Integer sortOrder;
    private Integer status;
    private LocalDateTime createTime;
}
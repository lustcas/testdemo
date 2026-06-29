package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeacherCollection {
    private Long id;
    private Long userId;
    private Long teacherId;
    private LocalDateTime createTime;
}

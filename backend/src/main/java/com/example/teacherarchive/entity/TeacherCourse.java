package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeacherCourse {
    private Long id;
    private Long teacherId;
    private String courseName;
    private Integer startYear;
    private Integer endYear;
    private LocalDateTime createTime;
}
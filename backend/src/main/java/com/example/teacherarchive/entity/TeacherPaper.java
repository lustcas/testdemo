package com.example.teacherarchive.entity;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TeacherPaper {
    private Long id;
    private Long teacherId;
    private String title;
    private String journalName;
    private LocalDate publishDate;
    private Integer isCore;
    private LocalDateTime createTime;
}
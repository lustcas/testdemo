package com.example.teacherarchive.dto.response;

import com.example.teacherarchive.entity.TeacherCourse;
import com.example.teacherarchive.entity.TeacherPaper;
import lombok.Data;

import java.util.List;

@Data
public class TeacherDetailResponse {
    private Long id;
    private String teacherNo;
    private String name;
    private String gender;
    private String genderStr;
    private String birthDate;
    private String photoUrl;
    private String departmentName;
    private String titleName;
    private String educationName;
    private String major;
    private String researchDirection;
    private String email;
    private String phone;
    private String address;
    private String entryDate;
    private Integer status;
    private String statusStr;
    private List<TeacherCourse> courses;
    private List<TeacherPaper> papers;
}
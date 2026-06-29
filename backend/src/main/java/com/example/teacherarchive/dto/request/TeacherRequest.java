package com.example.teacherarchive.dto.request;

import lombok.Data;

@Data
public class TeacherRequest {
    private String teacherNo;
    private String name;
    private String gender;
    private String birthDate;
    private Long departmentId;
    private Long titleId;
    private Long educationId;
    private String major;
    private String researchDirection;
    private String email;
    private String phone;
    private String address;
    private String entryDate;
}
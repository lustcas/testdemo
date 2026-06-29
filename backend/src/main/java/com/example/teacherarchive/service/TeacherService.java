package com.example.teacherarchive.service;

import com.example.teacherarchive.dto.request.TeacherRequest;
import com.example.teacherarchive.dto.response.TeacherDetailResponse;
import com.example.teacherarchive.entity.Teacher;

import java.util.List;

public interface TeacherService {
    Teacher add(TeacherRequest request, String photoUrl);
    Teacher update(Long id, TeacherRequest request, String photoUrl);
    void delete(Long id);
    TeacherDetailResponse findById(Long id);
    List<Teacher> findAll();
    List<Teacher> findByCondition(Long departmentId, Long titleId, Long educationId);
    List<Teacher> search(String keyword);
    Integer count();
}
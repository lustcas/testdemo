package com.example.teacherarchive.service;

import com.example.teacherarchive.entity.Education;

import java.util.List;

public interface EducationService {
    Education add(Education education);
    Education update(Long id, Education education);
    void delete(Long id);
    Education findById(Long id);
    List<Education> findAll();
    Integer count();
}
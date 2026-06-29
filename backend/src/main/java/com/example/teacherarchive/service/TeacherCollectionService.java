package com.example.teacherarchive.service;

import com.example.teacherarchive.entity.TeacherCollection;

import java.util.List;

public interface TeacherCollectionService {
    void add(Long userId, Long teacherId);
    void remove(Long userId, Long teacherId);
    boolean isCollected(Long userId, Long teacherId);
    List<TeacherCollection> findByUserId(Long userId);
}

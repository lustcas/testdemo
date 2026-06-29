package com.example.teacherarchive.service;

import com.example.teacherarchive.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department add(Department department);
    Department update(Long id, Department department);
    void delete(Long id);
    Department findById(Long id);
    List<Department> findAll();
    List<Department> findByParentId(Long parentId);
    Integer count();
}
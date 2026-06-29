package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.entity.Department;
import com.example.teacherarchive.mapper.DepartmentMapper;
import com.example.teacherarchive.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public Department add(Department department) {
        if (departmentMapper.findByName(department.getName()) != null) {
            throw new RuntimeException("部门名称已存在");
        }
        department.setStatus(1);
        departmentMapper.insert(department);
        return department;
    }

    @Override
    public Department update(Long id, Department department) {
        Department existing = departmentMapper.findById(id);
        if (existing == null) {
            throw new RuntimeException("部门不存在");
        }
        Department nameCheck = departmentMapper.findByName(department.getName());
        if (nameCheck != null && !nameCheck.getId().equals(id)) {
            throw new RuntimeException("部门名称已被使用");
        }
        department.setId(id);
        department.setStatus(1);
        departmentMapper.update(department);
        return department;
    }

    @Override
    public void delete(Long id) {
        Department department = departmentMapper.findById(id);
        if (department == null) {
            throw new RuntimeException("部门不存在");
        }
        departmentMapper.delete(id);
    }

    @Override
    public Department findById(Long id) {
        return departmentMapper.findById(id);
    }

    @Override
    public List<Department> findAll() {
        return departmentMapper.findAll();
    }

    @Override
    public List<Department> findByParentId(Long parentId) {
        return departmentMapper.findByParentId(parentId);
    }

    @Override
    public Integer count() {
        return departmentMapper.count();
    }
}
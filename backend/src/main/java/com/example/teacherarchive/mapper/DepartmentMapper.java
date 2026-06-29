package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DepartmentMapper {
    void insert(Department department);
    void update(Department department);
    void delete(@Param("id") Long id);
    Department findById(@Param("id") Long id);
    Department findByName(@Param("name") String name);
    List<Department> findAll();
    List<Department> findByParentId(@Param("parentId") Long parentId);
    Integer count();
}
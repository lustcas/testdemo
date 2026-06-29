package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeacherMapper {
    void insert(Teacher teacher);
    void update(Teacher teacher);
    void delete(@Param("id") Long id);
    Teacher findById(@Param("id") Long id);
    Teacher findByTeacherNo(@Param("teacherNo") String teacherNo);
    List<Teacher> findAll();
    List<Teacher> findByCondition(@Param("departmentId") Long departmentId, 
                                  @Param("titleId") Long titleId, 
                                  @Param("educationId") Long educationId);
    List<Teacher> search(@Param("keyword") String keyword);
    Integer count();
    List<Teacher> findByDepartment(@Param("departmentId") Long departmentId);
}
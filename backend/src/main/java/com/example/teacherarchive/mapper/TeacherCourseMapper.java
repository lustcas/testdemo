package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.TeacherCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeacherCourseMapper {
    void insert(TeacherCourse teacherCourse);
    void deleteByTeacherId(@Param("teacherId") Long teacherId);
    List<TeacherCourse> findByTeacherId(@Param("teacherId") Long teacherId);
}
package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.TeacherPaper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeacherPaperMapper {
    void insert(TeacherPaper teacherPaper);
    void deleteByTeacherId(@Param("teacherId") Long teacherId);
    List<TeacherPaper> findByTeacherId(@Param("teacherId") Long teacherId);
}
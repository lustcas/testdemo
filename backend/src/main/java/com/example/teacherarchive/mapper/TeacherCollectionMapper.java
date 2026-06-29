package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.TeacherCollection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeacherCollectionMapper {
    void insert(TeacherCollection collection);
    void delete(@Param("userId") Long userId, @Param("teacherId") Long teacherId);
    TeacherCollection findByUserIdAndTeacherId(@Param("userId") Long userId, @Param("teacherId") Long teacherId);
    List<TeacherCollection> findByUserId(@Param("userId") Long userId);
    Integer countByTeacherId(@Param("teacherId") Long teacherId);
}

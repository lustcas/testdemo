package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.Education;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EducationMapper {
    void insert(Education education);
    void update(Education education);
    void delete(@Param("id") Long id);
    Education findById(@Param("id") Long id);
    Education findByName(@Param("name") String name);
    List<Education> findAll();
    Integer count();
}
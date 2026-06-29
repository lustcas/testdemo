package com.example.teacherarchive.mapper;

import com.example.teacherarchive.entity.Title;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TitleMapper {
    void insert(Title title);
    void update(Title title);
    void delete(@Param("id") Long id);
    Title findById(@Param("id") Long id);
    Title findByName(@Param("name") String name);
    List<Title> findAll();
    Integer count();
}
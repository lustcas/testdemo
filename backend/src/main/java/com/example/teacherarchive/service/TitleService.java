package com.example.teacherarchive.service;

import com.example.teacherarchive.entity.Title;

import java.util.List;

public interface TitleService {
    Title add(Title title);
    Title update(Long id, Title title);
    void delete(Long id);
    Title findById(Long id);
    List<Title> findAll();
    Integer count();
}
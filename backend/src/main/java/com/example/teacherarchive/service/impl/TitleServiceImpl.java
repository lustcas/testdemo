package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.entity.Title;
import com.example.teacherarchive.mapper.TitleMapper;
import com.example.teacherarchive.service.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TitleServiceImpl implements TitleService {

    @Autowired
    private TitleMapper titleMapper;

    @Override
    public Title add(Title title) {
        if (titleMapper.findByName(title.getName()) != null) {
            throw new RuntimeException("职称名称已存在");
        }
        title.setStatus(1);
        titleMapper.insert(title);
        return title;
    }

    @Override
    public Title update(Long id, Title title) {
        Title existing = titleMapper.findById(id);
        if (existing == null) {
            throw new RuntimeException("职称不存在");
        }
        Title nameCheck = titleMapper.findByName(title.getName());
        if (nameCheck != null && !nameCheck.getId().equals(id)) {
            throw new RuntimeException("职称名称已被使用");
        }
        title.setId(id);
        title.setStatus(1);
        titleMapper.update(title);
        return title;
    }

    @Override
    public void delete(Long id) {
        Title title = titleMapper.findById(id);
        if (title == null) {
            throw new RuntimeException("职称不存在");
        }
        titleMapper.delete(id);
    }

    @Override
    public Title findById(Long id) {
        return titleMapper.findById(id);
    }

    @Override
    public List<Title> findAll() {
        return titleMapper.findAll();
    }

    @Override
    public Integer count() {
        return titleMapper.count();
    }
}
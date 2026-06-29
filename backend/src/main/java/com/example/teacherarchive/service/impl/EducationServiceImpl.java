package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.entity.Education;
import com.example.teacherarchive.mapper.EducationMapper;
import com.example.teacherarchive.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EducationServiceImpl implements EducationService {

    @Autowired
    private EducationMapper educationMapper;

    @Override
    public Education add(Education education) {
        if (educationMapper.findByName(education.getName()) != null) {
            throw new RuntimeException("学历名称已存在");
        }
        education.setStatus(1);
        educationMapper.insert(education);
        return education;
    }

    @Override
    public Education update(Long id, Education education) {
        Education existing = educationMapper.findById(id);
        if (existing == null) {
            throw new RuntimeException("学历不存在");
        }
        Education nameCheck = educationMapper.findByName(education.getName());
        if (nameCheck != null && !nameCheck.getId().equals(id)) {
            throw new RuntimeException("学历名称已被使用");
        }
        education.setId(id);
        education.setStatus(1);
        educationMapper.update(education);
        return education;
    }

    @Override
    public void delete(Long id) {
        Education education = educationMapper.findById(id);
        if (education == null) {
            throw new RuntimeException("学历不存在");
        }
        educationMapper.delete(id);
    }

    @Override
    public Education findById(Long id) {
        return educationMapper.findById(id);
    }

    @Override
    public List<Education> findAll() {
        return educationMapper.findAll();
    }

    @Override
    public Integer count() {
        return educationMapper.count();
    }
}
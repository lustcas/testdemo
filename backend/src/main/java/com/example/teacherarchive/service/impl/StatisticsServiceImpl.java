package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.dto.response.StatisticsResponse;
import com.example.teacherarchive.entity.Department;
import com.example.teacherarchive.entity.Education;
import com.example.teacherarchive.entity.Teacher;
import com.example.teacherarchive.entity.Title;
import com.example.teacherarchive.mapper.*;
import com.example.teacherarchive.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    @Autowired
    private TitleMapper titleMapper;

    @Autowired
    private EducationMapper educationMapper;

    @Override
    public StatisticsResponse getStatistics() {
        StatisticsResponse response = new StatisticsResponse();
        
        response.setTeacherCount(teacherMapper.count());
        response.setDepartmentCount(departmentMapper.count());
        response.setTitleCount(titleMapper.count());
        response.setEducationCount(educationMapper.count());
        
        List<Teacher> teachers = teacherMapper.findAll();
        List<Title> titles = titleMapper.findAll();
        List<Education> educations = educationMapper.findAll();
        List<Department> departments = departmentMapper.findAll();
        
        Map<Long, Integer> titleCountMap = new HashMap<>();
        Map<Long, Integer> educationCountMap = new HashMap<>();
        Map<Long, Integer> departmentCountMap = new HashMap<>();
        
        for (Teacher teacher : teachers) {
            titleCountMap.merge(teacher.getTitleId(), 1, Integer::sum);
            educationCountMap.merge(teacher.getEducationId(), 1, Integer::sum);
            departmentCountMap.merge(teacher.getDepartmentId(), 1, Integer::sum);
        }
        
        List<StatisticsResponse.TitleDistribution> titleDistributions = new ArrayList<>();
        for (Title title : titles) {
            StatisticsResponse.TitleDistribution td = new StatisticsResponse.TitleDistribution();
            td.setTitleName(title.getName());
            td.setCount(titleCountMap.getOrDefault(title.getId(), 0));
            titleDistributions.add(td);
        }
        response.setTitleDistribution(titleDistributions);
        
        List<StatisticsResponse.EducationDistribution> educationDistributions = new ArrayList<>();
        for (Education education : educations) {
            StatisticsResponse.EducationDistribution ed = new StatisticsResponse.EducationDistribution();
            ed.setEducationName(education.getName());
            ed.setCount(educationCountMap.getOrDefault(education.getId(), 0));
            educationDistributions.add(ed);
        }
        response.setEducationDistribution(educationDistributions);
        
        List<StatisticsResponse.DepartmentCount> departmentCounts = new ArrayList<>();
        for (Department department : departments) {
            StatisticsResponse.DepartmentCount dc = new StatisticsResponse.DepartmentCount();
            dc.setDepartmentName(department.getName());
            dc.setCount(departmentCountMap.getOrDefault(department.getId(), 0));
            departmentCounts.add(dc);
        }
        response.setDepartmentCountList(departmentCounts);
        
        return response;
    }
}
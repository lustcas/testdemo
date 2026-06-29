package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.entity.Department;
import com.example.teacherarchive.entity.Education;
import com.example.teacherarchive.entity.Title;
import com.example.teacherarchive.service.DepartmentService;
import com.example.teacherarchive.service.EducationService;
import com.example.teacherarchive.service.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BasicDataController {

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private TitleService titleService;

    @Autowired
    private EducationService educationService;

    @GetMapping("/department/list")
    public Result<List<Department>> getDepartmentList() {
        return Result.success(departmentService.findAll());
    }

    @GetMapping("/title/list")
    public Result<List<Title>> getTitleList() {
        return Result.success(titleService.findAll());
    }

    @GetMapping("/education/list")
    public Result<List<Education>> getEducationList() {
        return Result.success(educationService.findAll());
    }
}
package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.entity.Education;
import com.example.teacherarchive.service.EducationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EducationController {

    @Autowired
    private EducationService educationService;

    @PostMapping("/admin/education/add")
    public Result<Education> addEducation(@RequestBody Education education, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Education saved = educationService.add(education);
            return Result.success("添加成功", saved);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/education/edit/{id}")
    public Result<Education> editEducation(@PathVariable Long id, @RequestBody Education education, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Education updated = educationService.update(id, education);
            return Result.success("更新成功", updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/admin/education/delete/{id}")
    public Result<String> deleteEducation(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            educationService.delete(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
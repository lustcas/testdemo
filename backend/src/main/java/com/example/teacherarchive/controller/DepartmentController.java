package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.entity.Department;
import com.example.teacherarchive.service.DepartmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping("/admin/department/add")
    public Result<Department> addDepartment(@RequestBody Department department, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Department saved = departmentService.add(department);
            return Result.success("添加成功", saved);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/department/edit/{id}")
    public Result<Department> editDepartment(@PathVariable Long id, @RequestBody Department department, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Department updated = departmentService.update(id, department);
            return Result.success("更新成功", updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/admin/department/delete/{id}")
    public Result<String> deleteDepartment(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            departmentService.delete(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
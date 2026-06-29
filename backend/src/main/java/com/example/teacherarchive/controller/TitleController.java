package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.entity.Title;
import com.example.teacherarchive.service.TitleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TitleController {

    @Autowired
    private TitleService titleService;

    @PostMapping("/admin/title/add")
    public Result<Title> addTitle(@RequestBody Title title, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Title saved = titleService.add(title);
            return Result.success("添加成功", saved);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/admin/title/edit/{id}")
    public Result<Title> editTitle(@PathVariable Long id, @RequestBody Title title, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Title updated = titleService.update(id, title);
            return Result.success("更新成功", updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/admin/title/delete/{id}")
    public Result<String> deleteTitle(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            titleService.delete(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
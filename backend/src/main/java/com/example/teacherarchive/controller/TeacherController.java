package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.request.TeacherRequest;
import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.dto.response.TeacherDetailResponse;
import com.example.teacherarchive.entity.Teacher;
import com.example.teacherarchive.service.ExcelExportService;
import com.example.teacherarchive.service.TeacherService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;
    
    @Autowired
    private ExcelExportService excelExportService;

    private static final String UPLOAD_DIR = "./uploads/photos/";

    @GetMapping("/list")
    public Result<List<Teacher>> getTeacherList(
            @RequestParam(required = false) Long departmentId,
            @RequestParam(required = false) Long titleId,
            @RequestParam(required = false) Long educationId) {
        List<Teacher> teachers;
        if (departmentId != null || titleId != null || educationId != null) {
            teachers = teacherService.findByCondition(departmentId, titleId, educationId);
        } else {
            teachers = teacherService.findAll();
        }
        return Result.success(teachers);
    }

    @GetMapping("/detail/{id}")
    public Result<TeacherDetailResponse> getTeacherDetail(@PathVariable Long id) {
        TeacherDetailResponse detail = teacherService.findById(id);
        if (detail == null) {
            return Result.error("教师不存在");
        }
        return Result.success(detail);
    }

    @GetMapping("/search")
    public Result<List<Teacher>> searchTeachers(@RequestParam String keyword) {
        List<Teacher> teachers = teacherService.search(keyword);
        return Result.success(teachers);
    }

    @PostMapping("/add")
    public Result<Teacher> addTeacher(
            @RequestParam("teacherNo") String teacherNo,
            @RequestParam("name") String name,
            @RequestParam("gender") String gender,
            @RequestParam("birthDate") String birthDate,
            @RequestParam("departmentId") Long departmentId,
            @RequestParam("titleId") Long titleId,
            @RequestParam("educationId") Long educationId,
            @RequestParam(value = "major", required = false) String major,
            @RequestParam(value = "researchDirection", required = false) String researchDirection,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam(value = "address", required = false) String address,
            @RequestParam(value = "entryDate", required = false) String entryDate,
            @RequestParam(value = "photo", required = false) MultipartFile photo,
            HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            String photoUrl = null;
            if (photo != null && !photo.isEmpty()) {
                photoUrl = savePhoto(photo);
            }
            TeacherRequest request = new TeacherRequest();
            request.setTeacherNo(teacherNo);
            request.setName(name);
            request.setGender(gender);
            request.setBirthDate(birthDate);
            request.setDepartmentId(departmentId);
            request.setTitleId(titleId);
            request.setEducationId(educationId);
            request.setMajor(major);
            request.setResearchDirection(researchDirection);
            request.setEmail(email);
            request.setPhone(phone);
            request.setAddress(address);
            request.setEntryDate(entryDate);
            Teacher teacher = teacherService.add(request, photoUrl);
            return Result.success("添加成功", teacher);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/edit/{id}")
    public Result<Teacher> editTeacher(
            @PathVariable Long id,
            @RequestParam("teacherNo") String teacherNo,
            @RequestParam("name") String name,
            @RequestParam("gender") String gender,
            @RequestParam("birthDate") String birthDate,
            @RequestParam("departmentId") Long departmentId,
            @RequestParam("titleId") Long titleId,
            @RequestParam("educationId") Long educationId,
            @RequestParam(value = "major", required = false) String major,
            @RequestParam(value = "researchDirection", required = false) String researchDirection,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam(value = "address", required = false) String address,
            @RequestParam(value = "entryDate", required = false) String entryDate,
            @RequestParam(value = "photo", required = false) MultipartFile photo,
            HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            String photoUrl = null;
            if (photo != null && !photo.isEmpty()) {
                photoUrl = savePhoto(photo);
            }
            TeacherRequest request = new TeacherRequest();
            request.setTeacherNo(teacherNo);
            request.setName(name);
            request.setGender(gender);
            request.setBirthDate(birthDate);
            request.setDepartmentId(departmentId);
            request.setTitleId(titleId);
            request.setEducationId(educationId);
            request.setMajor(major);
            request.setResearchDirection(researchDirection);
            request.setEmail(email);
            request.setPhone(phone);
            request.setAddress(address);
            request.setEntryDate(entryDate);
            Teacher teacher = teacherService.update(id, request, photoUrl);
            return Result.success("更新成功", teacher);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/delete/{id}")
    public Result<String> deleteTeacher(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            teacherService.delete(id);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/export")
    public void exportTeachers(HttpServletResponse response,
                               @RequestParam(required = false) Long departmentId,
                               @RequestParam(required = false) Long titleId,
                               @RequestParam(required = false) Long educationId) throws IOException {
        List<Teacher> teachers;
        if (departmentId != null || titleId != null || educationId != null) {
            teachers = teacherService.findByCondition(departmentId, titleId, educationId);
        } else {
            teachers = teacherService.findAll();
        }
        
        byte[] excelData = excelExportService.exportTeachersToExcel(teachers);
        
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("教师信息_" + System.currentTimeMillis() + ".xlsx", StandardCharsets.UTF_8);
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName);
        response.setContentLength(excelData.length);
        
        try (OutputStream outputStream = response.getOutputStream()) {
            outputStream.write(excelData);
            outputStream.flush();
        }
    }

    @PostMapping("/batch-delete")
    public Result<String> batchDeleteTeachers(@RequestBody List<Long> ids, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            for (Long id : ids) {
                teacherService.delete(id);
            }
            return Result.success("批量删除成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    private String savePhoto(MultipartFile photo) throws IOException {
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String originalFilename = photo.getOriginalFilename();
        String extension = originalFilename != null && originalFilename.contains(".")
                ? originalFilename.substring(originalFilename.lastIndexOf(".")) : ".jpg";
        String fileName = UUID.randomUUID().toString() + extension;
        File dest = new File(UPLOAD_DIR + fileName);
        photo.transferTo(dest);
        return "/uploads/photos/" + fileName;
    }
}
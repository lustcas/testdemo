package com.example.teacherarchive.service.impl;

import com.example.teacherarchive.dto.request.TeacherRequest;
import com.example.teacherarchive.dto.response.TeacherDetailResponse;
import com.example.teacherarchive.entity.Department;
import com.example.teacherarchive.entity.Education;
import com.example.teacherarchive.entity.Teacher;
import com.example.teacherarchive.entity.Title;
import com.example.teacherarchive.mapper.*;
import com.example.teacherarchive.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherMapper teacherMapper;

    @Autowired
    private DepartmentMapper departmentMapper;

    @Autowired
    private TitleMapper titleMapper;

    @Autowired
    private EducationMapper educationMapper;

    @Autowired
    private TeacherCourseMapper teacherCourseMapper;

    @Autowired
    private TeacherPaperMapper teacherPaperMapper;

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public Teacher add(TeacherRequest request, String photoUrl) {
        if (teacherMapper.findByTeacherNo(request.getTeacherNo()) != null) {
            throw new RuntimeException("工号已存在");
        }
        Teacher teacher = convertRequestToEntity(request);
        teacher.setPhotoUrl(photoUrl);
        teacher.setStatus(1);
        teacherMapper.insert(teacher);
        return teacher;
    }

    @Override
    public Teacher update(Long id, TeacherRequest request, String photoUrl) {
        Teacher teacher = teacherMapper.findById(id);
        if (teacher == null) {
            throw new RuntimeException("教师不存在");
        }
        Teacher existing = teacherMapper.findByTeacherNo(request.getTeacherNo());
        if (existing != null && !existing.getId().equals(id)) {
            throw new RuntimeException("工号已被使用");
        }
        teacher = convertRequestToEntity(request);
        teacher.setId(id);
        if (photoUrl != null) {
            teacher.setPhotoUrl(photoUrl);
        }
        teacher.setStatus(1);
        teacherMapper.update(teacher);
        return teacher;
    }

    @Override
    public void delete(Long id) {
        Teacher teacher = teacherMapper.findById(id);
        if (teacher == null) {
            throw new RuntimeException("教师不存在");
        }
        teacherMapper.delete(id);
        teacherCourseMapper.deleteByTeacherId(id);
        teacherPaperMapper.deleteByTeacherId(id);
    }

    @Override
    public TeacherDetailResponse findById(Long id) {
        Teacher teacher = teacherMapper.findById(id);
        if (teacher == null) {
            return null;
        }
        return convertEntityToDetailResponse(teacher);
    }

    @Override
    public List<Teacher> findAll() {
        List<Teacher> teachers = teacherMapper.findAll();
        enrichTeachersWithNames(teachers);
        return teachers;
    }

    @Override
    public List<Teacher> findByCondition(Long departmentId, Long titleId, Long educationId) {
        List<Teacher> teachers = teacherMapper.findByCondition(departmentId, titleId, educationId);
        enrichTeachersWithNames(teachers);
        return teachers;
    }

    @Override
    public List<Teacher> search(String keyword) {
        return teacherMapper.search(keyword);
    }

    @Override
    public Integer count() {
        return teacherMapper.count();
    }

    private Teacher convertRequestToEntity(TeacherRequest request) {
        Teacher teacher = new Teacher();
        teacher.setTeacherNo(request.getTeacherNo());
        teacher.setName(request.getName());
        teacher.setGender(request.getGender());
        if (request.getBirthDate() != null && !request.getBirthDate().isEmpty()) {
            teacher.setBirthDate(LocalDate.parse(request.getBirthDate(), formatter));
        }
        teacher.setDepartmentId(request.getDepartmentId());
        teacher.setTitleId(request.getTitleId());
        teacher.setEducationId(request.getEducationId());
        teacher.setMajor(request.getMajor());
        teacher.setResearchDirection(request.getResearchDirection());
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setAddress(request.getAddress());
        if (request.getEntryDate() != null && !request.getEntryDate().isEmpty()) {
            teacher.setEntryDate(LocalDate.parse(request.getEntryDate(), formatter));
        }
        return teacher;
    }

    private TeacherDetailResponse convertEntityToDetailResponse(Teacher teacher) {
        TeacherDetailResponse response = new TeacherDetailResponse();
        response.setId(teacher.getId());
        response.setTeacherNo(teacher.getTeacherNo());
        response.setName(teacher.getName());
        response.setGender(teacher.getGender());
        response.setGenderStr("1".equals(teacher.getGender()) ? "男" : "女");
        response.setBirthDate(teacher.getBirthDate() != null ? teacher.getBirthDate().format(formatter) : "");
        response.setPhotoUrl(teacher.getPhotoUrl());
        
        Department department = departmentMapper.findById(teacher.getDepartmentId());
        response.setDepartmentName(department != null ? department.getName() : "");
        
        Title title = titleMapper.findById(teacher.getTitleId());
        response.setTitleName(title != null ? title.getName() : "");
        
        Education education = educationMapper.findById(teacher.getEducationId());
        response.setEducationName(education != null ? education.getName() : "");
        
        response.setMajor(teacher.getMajor());
        response.setResearchDirection(teacher.getResearchDirection());
        response.setEmail(teacher.getEmail());
        response.setPhone(teacher.getPhone());
        response.setAddress(teacher.getAddress());
        response.setEntryDate(teacher.getEntryDate() != null ? teacher.getEntryDate().format(formatter) : "");
        response.setStatus(teacher.getStatus());
        response.setStatusStr(teacher.getStatus() == 1 ? "在职" : "已离职");
        
        response.setCourses(teacherCourseMapper.findByTeacherId(teacher.getId()));
        response.setPapers(teacherPaperMapper.findByTeacherId(teacher.getId()));
        
        return response;
    }
    
    private void enrichTeachersWithNames(List<Teacher> teachers) {
        for (Teacher teacher : teachers) {
            if (teacher.getDepartmentId() != null) {
                Department department = departmentMapper.findById(teacher.getDepartmentId());
                teacher.setDepartmentName(department != null ? department.getName() : "");
            }
            if (teacher.getTitleId() != null) {
                Title title = titleMapper.findById(teacher.getTitleId());
                teacher.setTitleName(title != null ? title.getName() : "");
            }
            if (teacher.getEducationId() != null) {
                Education education = educationMapper.findById(teacher.getEducationId());
                teacher.setEducationName(education != null ? education.getName() : "");
            }
        }
    }
}
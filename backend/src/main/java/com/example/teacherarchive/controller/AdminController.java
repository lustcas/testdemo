package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.request.LoginRequest;
import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.dto.response.StatisticsResponse;
import com.example.teacherarchive.entity.Admin;
import com.example.teacherarchive.entity.User;
import com.example.teacherarchive.mapper.AdminMapper;
import com.example.teacherarchive.service.AdminService;
import com.example.teacherarchive.service.StatisticsService;
import com.example.teacherarchive.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    
    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private StatisticsService statisticsService;
    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request, HttpSession session) {
        try {
            Admin admin = adminService.login(request);
            session.setAttribute("adminId", admin.getId());
            session.setAttribute("username", admin.getUsername());
            session.setAttribute("role", "admin");
            Map<String, Object> data = new HashMap<>();
            data.put("id", admin.getId());
            data.put("username", admin.getUsername());
            data.put("realName", admin.getRealName());
            return Result.success("登录成功", data);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/logout")
    public Result<String> logout(HttpSession session) {
        session.invalidate();
        return Result.success("退出成功", null);
    }

    @GetMapping("/statistics")
    public Result<StatisticsResponse> getStatistics(HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        StatisticsResponse statistics = statisticsService.getStatistics();
        return Result.success(statistics);
    }

    @GetMapping("/user/list")
    public Result<List<Map<String, Object>>> getUserList(@RequestParam(required = false) String keyword, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        List<Map<String, Object>> result;
        if (keyword != null && !keyword.isEmpty()) {
            result = userService.search(keyword).stream()
                    .map(u -> {
                        Map<String, Object> map = new HashMap<>();
                        map.put("id", u.getId());
                        map.put("username", u.getUsername());
                        map.put("realName", u.getRealName());
                        map.put("email", u.getEmail());
                        map.put("phone", u.getPhone());
                        map.put("status", u.getStatus());
                        map.put("createTime", u.getCreateTime());
                        return map;
                    }).toList();
        } else {
            result = userService.findAll().stream()
                    .map(u -> {
                        Map<String, Object> map = new HashMap<>();
                        map.put("id", u.getId());
                        map.put("username", u.getUsername());
                        map.put("realName", u.getRealName());
                        map.put("email", u.getEmail());
                        map.put("phone", u.getPhone());
                        map.put("status", u.getStatus());
                        map.put("createTime", u.getCreateTime());
                        return map;
                    }).toList();
        }
        return Result.success(result);
    }

    @GetMapping("/user/status/{id}")
    public Result<String> toggleUserStatus(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            userService.updateStatus(id, userService.findById(id).getStatus() == 1 ? 0 : 1);
            return Result.success("操作成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    // 重置管理员密码（仅用于调试）
    @PostMapping("/reset-password")
    public Result<String> resetAdminPassword(@RequestParam String username, @RequestParam String newPassword) {
        try {
            Admin admin = adminMapper.findByUsername(username);
            if (admin == null) {
                return Result.error("用户不存在");
            }
            admin.setPassword(passwordEncoder.encode(newPassword));
            adminMapper.update(admin);
            return Result.success("密码重置成功", null);
        } catch (Exception e) {
            return Result.error("密码重置失败: " + e.getMessage());
        }
    }
    
    // 获取所有管理员列表（仅用于调试）
    @GetMapping("/list")
    public Result<List<Admin>> listAdmins() {
        try {
            List<Admin> admins = adminMapper.findAll();
            for (Admin admin : admins) {
                admin.setPassword(null);
            }
            return Result.success(admins);
        } catch (Exception e) {
            return Result.error("获取管理员列表失败: " + e.getMessage());
        }
    }

    @PostMapping("/user/add")
    public Result<String> addUser(@RequestBody Map<String, Object> data, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            User user = new User();
            user.setUsername((String) data.get("username"));
            user.setPassword(passwordEncoder.encode((String) data.get("password")));
            user.setRealName((String) data.get("realName"));
            user.setEmail((String) data.get("email"));
            user.setPhone((String) data.get("phone"));
            user.setStatus(1);
            userService.update(user);
            return Result.success("添加成功", null);
        } catch (Exception e) {
            return Result.error("添加失败: " + e.getMessage());
        }
    }

    @PostMapping("/user/edit")
    public Result<String> editUser(@RequestBody Map<String, Object> data, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            Long id = Long.valueOf((Integer) data.get("id"));
            User user = userService.findById(id);
            user.setRealName((String) data.get("realName"));
            user.setEmail((String) data.get("email"));
            user.setPhone((String) data.get("phone"));
            if (data.get("password") != null && !((String) data.get("password")).isEmpty()) {
                user.setPassword(passwordEncoder.encode((String) data.get("password")));
            }
            userService.update(user);
            return Result.success("更新成功", null);
        } catch (Exception e) {
            return Result.error("更新失败: " + e.getMessage());
        }
    }

    @GetMapping("/user/delete/{id}")
    public Result<String> deleteUser(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("adminId") == null) {
            return Result.error(401, "请先登录");
        }
        try {
            User user = userService.findById(id);
            user.setStatus(0);
            userService.update(user);
            return Result.success("删除成功", null);
        } catch (Exception e) {
            return Result.error("删除失败: " + e.getMessage());
        }
    }
}
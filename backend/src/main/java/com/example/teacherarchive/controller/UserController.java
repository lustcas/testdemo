package com.example.teacherarchive.controller;

import com.example.teacherarchive.dto.request.LoginRequest;
import com.example.teacherarchive.dto.request.RegisterRequest;
import com.example.teacherarchive.dto.response.Result;
import com.example.teacherarchive.entity.User;
import com.example.teacherarchive.mapper.UserMapper;
import com.example.teacherarchive.service.TeacherCollectionService;
import com.example.teacherarchive.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private TeacherCollectionService collectionService;
    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/register")
    public Result<User> register(@RequestBody RegisterRequest request) {
        try {
            User user = userService.register(request);
            return Result.success("注册成功", user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request, HttpSession session) {
        try {
            User user = userService.login(request);
            session.setAttribute("userId", user.getId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", "user");
            Map<String, Object> data = new HashMap<>();
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("realName", user.getRealName());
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

    @GetMapping("/profile")
    public Result<User> profile(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error(401, "请先登录");
        }
        User user = userService.findById(userId);
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }

    @PostMapping("/profile/update")
    public Result<User> updateProfile(@RequestBody User user, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error(401, "请先登录");
        }
        try {
            User existing = userService.findById(userId);
            if (existing == null) {
                return Result.error("用户不存在");
            }
            if (user.getRealName() != null) existing.setRealName(user.getRealName());
            if (user.getEmail() != null) existing.setEmail(user.getEmail());
            if (user.getPhone() != null) existing.setPhone(user.getPhone());
            userService.update(existing);
            existing.setPassword(null);
            return Result.success("更新成功", existing);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/collections")
    public Result<List<Map<String, Object>>> getCollections(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error(401, "请先登录");
        }
        try {
            List<Map<String, Object>> result = collectionService.findByUserId(userId).stream()
                    .map(c -> {
                        Map<String, Object> map = new HashMap<>();
                        map.put("teacherId", c.getTeacherId());
                        map.put("createTime", c.getCreateTime());
                        return map;
                    }).toList();
            return Result.success(result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/collection/add")
    public Result<String> addCollection(@RequestParam Long teacherId, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error(401, "请先登录");
        }
        try {
            collectionService.add(userId, teacherId);
            return Result.success("收藏成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/collection/remove")
    public Result<String> removeCollection(@RequestParam Long teacherId, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.error(401, "请先登录");
        }
        try {
            collectionService.remove(userId, teacherId);
            return Result.success("取消收藏成功", null);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/collection/check")
    public Result<Boolean> checkCollection(@RequestParam Long teacherId, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return Result.success(false);
        }
        boolean collected = collectionService.isCollected(userId, teacherId);
        return Result.success(collected);
    }
    
    // 重置用户密码（仅用于调试）
    @PostMapping("/reset-password")
    public Result<String> resetUserPassword(@RequestParam String username, @RequestParam String newPassword) {
        try {
            User user = userMapper.findByUsername(username);
            if (user == null) {
                return Result.error("用户不存在");
            }
            user.setPassword(passwordEncoder.encode(newPassword));
            userMapper.update(user);
            return Result.success("密码重置成功", null);
        } catch (Exception e) {
            return Result.error("密码重置失败: " + e.getMessage());
        }
    }
    
    // 创建测试用户（仅用于调试）
    @PostMapping("/create-test-user")
    public Result<String> createTestUser(@RequestParam String username, @RequestParam String password, @RequestParam String realName) {
        try {
            User existing = userMapper.findByUsername(username);
            if (existing != null) {
                return Result.error("用户已存在");
            }
            User user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setRealName(realName);
            user.setEmail(username + "@example.com");
            user.setPhone("13800000000");
            user.setStatus(1);
            userMapper.insert(user);
            return Result.success("用户创建成功: " + username + " / " + password, null);
        } catch (Exception e) {
            return Result.error("用户创建失败: " + e.getMessage());
        }
    }
}
package com.example.bookstore.controller;

import com.example.bookstore.entity.User;
import com.example.bookstore.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserMapper userMapper;

    // 登录
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User loginUser) {
        Map<String, Object> result = new HashMap<>();
        User user = userMapper.findByUsername(loginUser.getUsername());
        if (user == null) {
            result.put("success", false);
            result.put("message", "用户不存在,请先注册");
            return result;
        }
        if (!user.getPassword().equals(loginUser.getPassword())) {
            result.put("success", false);
            result.put("message", "密码错误");
            return result;
        }
        result.put("success", true);
        result.put("user", user);
        return result;
    }

    // 注册（默认普通用户 USER）
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User newUser) {
        Map<String, Object> result = new HashMap<>();
        if (userMapper.findByUsername(newUser.getUsername()) != null) {
            result.put("success", false);
            result.put("message", "用户名已存在");
            return result;
        }

        // 如果前端传了 ADMIN 就用 ADMIN，否则默认 USER
        String role = newUser.getRole();
        if ("ADMIN".equals(role)) {
            newUser.setRole("ADMIN");
        } else {
            newUser.setRole("USER");
        }

        userMapper.insert(newUser);
        result.put("success", true);
        result.put("message", "注册成功");
        return result;
    }
}
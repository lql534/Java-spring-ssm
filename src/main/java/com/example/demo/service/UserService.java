package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String register(String userId, String password) {
        User existingUser = userMapper.findById(userId);
        if (existingUser != null) {
            return "用户已存在";
        }
        
        String encodedPassword = passwordEncoder.encode(password);
        User user = new User(userId, encodedPassword);
        int result = userMapper.insert(user);
        
        return result > 0 ? "注册成功" : "注册失败";
    }

    public String login(String userId, String password) {
        User user = userMapper.findById(userId);
        if (user == null) {
            return "用户不存在";
        }
        
        if (!passwordEncoder.matches(password, user.getPassword())) {
            return "密码错误";
        }
        
        return JwtUtil.generateToken(userId);
    }

    public String changePassword(String userId, String oldPassword, String newPassword) {
        User user = userMapper.findById(userId);
        if (user == null) {
            return "用户不存在";
        }
        
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return "旧密码错误";
        }
        
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
        int result = userMapper.updatePassword(user);
        
        return result > 0 ? "密码修改成功" : "密码修改失败";
    }

    public boolean validateToken(String token) {
        return JwtUtil.validateToken(token);
    }

    public String extractUserId(String token) {
        return JwtUtil.extractUserId(token);
    }
}
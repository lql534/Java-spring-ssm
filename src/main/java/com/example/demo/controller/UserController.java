package com.example.demo.controller;

import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String userId = request.get("id");
        String password = request.get("password");
        
        if (userId == null || password == null || userId.isEmpty() || password.isEmpty()) {
            response.put("success", false);
            response.put("message", "用户名和密码不能为空");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        String result = userService.register(userId, password);
        response.put("success", result.equals("注册成功"));
        response.put("message", result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String userId = request.get("id");
        String password = request.get("password");
        
        if (userId == null || password == null || userId.isEmpty() || password.isEmpty()) {
            response.put("success", false);
            response.put("message", "用户名和密码不能为空");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        String result = userService.login(userId, password);
        if (result.equals("用户不存在") || result.equals("密码错误")) {
            response.put("success", false);
            response.put("message", result);
            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
        
        response.put("success", true);
        response.put("message", "登录成功");
        response.put("token", result);
        response.put("expireTime", "7天");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/changePassword")
    public ResponseEntity<Map<String, Object>> changePassword(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String userId = request.get("id");
        String oldPassword = request.get("oldPassword");
        String newPassword = request.get("newPassword");
        
        if (userId == null || oldPassword == null || newPassword == null || 
            userId.isEmpty() || oldPassword.isEmpty() || newPassword.isEmpty()) {
            response.put("success", false);
            response.put("message", "参数不能为空");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        String result = userService.changePassword(userId, oldPassword, newPassword);
        response.put("success", result.equals("密码修改成功"));
        response.put("message", result);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/validateToken")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String token = request.get("token");
        
        if (token == null || token.isEmpty()) {
            response.put("valid", false);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        boolean isValid = userService.validateToken(token);
        response.put("valid", isValid);
        
        if (isValid) {
            response.put("userId", userService.extractUserId(token));
        }
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
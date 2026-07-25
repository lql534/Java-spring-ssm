package com.example.demo.controller;

import com.example.demo.entiy.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 查询所有学生
     */
    @GetMapping("/findAll")
    public ResponseEntity<List<Student>> findAll() {
        List<Student> students = studentService.findAll();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    /**
     * 根据ID查询学生
     */
    @GetMapping("/findById/{id}")
    public ResponseEntity<Student> findById(@PathVariable String id) {
        Student student = studentService.findById(id);
        return student != null ? new ResponseEntity<>(student, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * 查询学生及其班级信息
     */
    @GetMapping("/findAllWithClass")
    public ResponseEntity<List<Student>> findAllWithClass() {
        List<Student> students = studentService.findAllWithClass();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    /**
     * 查询学生及其课程信息
     */
    @GetMapping("/findAllWithCourses/{id}")
    public ResponseEntity<List<Student>> findAllWithCourses(@PathVariable String id) {
        List<Student> students = studentService.findAllWithCourses(id);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    /**
     * 条件查询
     */
    @PostMapping("/findByCondition")
    public ResponseEntity<List<Student>> findByCondition(@RequestBody Map<String, Object> condition) {
        List<Student> students = studentService.findByCondition(condition);
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/deleteBatch")
    public ResponseEntity<String> deleteBatch(@RequestBody List<String> ids) {
        int result = studentService.deleteBatch(ids);
        return new ResponseEntity<>("删除成功，共删除 " + result + " 条记录", HttpStatus.OK);
    }

    /**
     * 批量插入
     */
    @PostMapping("/insertBatch")
    public ResponseEntity<String> insertBatch(@RequestBody List<Student> students) {
        int result = studentService.insertBatch(students);
        return new ResponseEntity<>("插入成功，共插入 " + result + " 条记录", HttpStatus.OK);
    }
}
package com.example.demo.service;

import com.example.demo.entiy.Student;
import com.example.demo.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StudentService {
    @Autowired
    StudentMapper studentMapper;

    public List<Student> findAll() {
        return studentMapper.findAll();
    }

    public Student findById(String id) {
        return studentMapper.findById(id);
    }

    public List<Student> findAllWithClass() {
        return studentMapper.findAllWithClass();
    }

    public List<Student> findAllWithCourses(String id) {
        return studentMapper.findAllWithCourses(id);
    }

    public List<Student> findByCondition(Map<String, Object> condition) {
        return studentMapper.findByCondition(condition);
    }

    public int deleteBatch(List<String> ids) {
        return studentMapper.deleteBatch(ids);
    }

    public int insertBatch(List<Student> students) {
        return studentMapper.insertBatch(students);
    }
}
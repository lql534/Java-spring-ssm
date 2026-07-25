package com.example.demo.mapper;

import com.example.demo.entiy.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    List<Student> findAll();

    Student findById(@Param("id") String id);

    List<Student> findAllWithClass();

    List<Student> findAllWithCourses(@Param("id") String id);

    List<Student> findByCondition(Map<String, Object> condition);

    int deleteBatch(@Param("list") List<String> ids);

    int insertBatch(@Param("list") List<Student> students);
}
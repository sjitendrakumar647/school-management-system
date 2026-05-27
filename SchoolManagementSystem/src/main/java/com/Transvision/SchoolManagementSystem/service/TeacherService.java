package com.Transvision.SchoolManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Transvision.SchoolManagementSystem.entity.Teacher;
import com.Transvision.SchoolManagementSystem.entity.TeacherEntity;

@Service
public interface TeacherService {
    Teacher save(Teacher teacher);
    List<TeacherEntity> findAllTeachers();
    Teacher findTeacher(Integer id);
    String delete(Integer id);
    TeacherEntity update(Integer id, Teacher teacher);
    
}

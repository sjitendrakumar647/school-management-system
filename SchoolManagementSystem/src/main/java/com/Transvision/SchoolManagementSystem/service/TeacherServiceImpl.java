package com.Transvision.SchoolManagementSystem.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Transvision.SchoolManagementSystem.entity.Teacher;
import com.Transvision.SchoolManagementSystem.entity.TeacherEntity;
import com.Transvision.SchoolManagementSystem.repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    TeacherRepository repo;

    @Override
    public Teacher save(Teacher teacher) {
        TeacherEntity teacherEntity = new TeacherEntity();
        BeanUtils.copyProperties(teacher, teacherEntity);
        if (repo.existsById(teacherEntity.getTid())) {
            return null;
        }
        TeacherEntity save = repo.save(teacherEntity);
        BeanUtils.copyProperties(save, teacher);
        return teacher;
    }

    @Override
    public List<TeacherEntity> findAllTeachers() {
        return repo.findAll();
    }

    @Override
    public Teacher findTeacher(Integer id) {
        if (!repo.existsById(id)) {
            return null;
        }
        TeacherEntity teacherEntity = repo.findById(id).get();
        Teacher teacher = new Teacher();
        BeanUtils.copyProperties(teacherEntity, teacher);

        return teacher;
    }


    @Override
    public String delete(Integer id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Teacher deleted successfully";
        }
        return "data not found";
    }

    @Override
    public TeacherEntity update(Integer id, Teacher teacher) {
        if (repo.existsById(id)) {
            TeacherEntity teacherEntity = new TeacherEntity();
            BeanUtils.copyProperties(teacher, teacherEntity);
            return repo.save(teacherEntity);
        }
        return null;
    }

}

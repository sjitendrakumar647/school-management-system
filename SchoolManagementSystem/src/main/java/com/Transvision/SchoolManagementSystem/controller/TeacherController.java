package com.Transvision.SchoolManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Transvision.SchoolManagementSystem.entity.Teacher;
import com.Transvision.SchoolManagementSystem.entity.TeacherEntity;
import com.Transvision.SchoolManagementSystem.service.TeacherService;

@RestController
@RequestMapping("/teachers")
@CrossOrigin(origins = "http://127.0.0.1:5501")
public class TeacherController {

    @Autowired
    TeacherService service;

    // save the teacher
    @PostMapping
    public String save(@RequestBody Teacher teacher) {
        Teacher teacher1 = service.save(teacher);
        if (teacher1 == null) {
            return "teacher already exists";
        }
        return teacher1.getName() + " added successfully";
    }

    // get all saved teacher
    @GetMapping
    public List<TeacherEntity> getAll() {
        return service.findAllTeachers();
    }

    @GetMapping("/{id}")
    public Teacher getTeacher(@PathVariable Integer id) {
        return service.findTeacher(id);
    }

    // delete by id
    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable Integer id) {
        return service.delete(id);
    }

    // update the record
    @PutMapping("/{id}")
    public String updateTeacher(@PathVariable Integer id, @RequestBody Teacher teacher) {
        TeacherEntity teacherEntity = service.update(id, teacher);
        if (teacherEntity == null) {
            return "no teacher found";
        }
        return teacherEntity.getName() + " updated successfully";
    }


        // @GetMapping("/sorted")
        // public List<TeacherEntity> getSortedByName(){
        // return service.getSortedByName();
        // }

}

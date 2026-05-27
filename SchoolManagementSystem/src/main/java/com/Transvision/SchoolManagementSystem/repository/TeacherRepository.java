package com.Transvision.SchoolManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Transvision.SchoolManagementSystem.entity.TeacherEntity;

public interface TeacherRepository extends JpaRepository<TeacherEntity, Integer> {
    
}

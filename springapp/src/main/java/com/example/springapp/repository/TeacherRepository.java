package com.example.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springapp.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}
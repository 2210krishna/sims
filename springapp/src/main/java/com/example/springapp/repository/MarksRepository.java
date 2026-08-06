package com.example.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springapp.entity.Marks;

public interface MarksRepository extends JpaRepository<Marks, Long> {

}
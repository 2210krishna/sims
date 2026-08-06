package com.example.springapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "marks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Marks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(nullable = false)
    private Double internal1 = 0.0;

    @Column(nullable = false)
    private Double internal2 = 0.0;

    @Column(nullable = false)
    private Double assignment = 0.0;

    @Column(nullable = false)
    private Double semesterExam = 0.0;

    @Column(nullable = false)
    private Double total = 0.0;

    @Column(length = 2)
    private String grade;
}
package com.example.springapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "class_rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassRoom
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Class name is required")
    @Column(nullable = false)
    private String className;

    @NotBlank(message = "Section is required")
    @Column(nullable = false)
    private String section;

    @Column(nullable = false)
    private Integer year;

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(nullable = false)
    private boolean active = true;
}
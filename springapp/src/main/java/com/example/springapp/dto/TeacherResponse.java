package com.example.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TeacherResponse {

    private Long id;

    private String name;

    private String employeeId;

    private String email;

    private String phone;

    private String department;
}
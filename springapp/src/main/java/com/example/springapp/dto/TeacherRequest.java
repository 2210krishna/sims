package com.example.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherRequest {

    private String username;
    private String password;

    private String name;
    private String employeeId;
    private String email;
    private String phone;

    private Long departmentId;
}
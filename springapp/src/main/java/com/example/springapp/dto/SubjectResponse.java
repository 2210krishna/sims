package com.example.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SubjectResponse {

    private Long id;
    private String subjectName;
    private String subjectCode;
    private Integer credits;
    private Long departmentId;
    private String departmentName;
    private boolean active;
}

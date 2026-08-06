package com.example.springapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectRequest {

    private String subjectName;
    private String subjectCode;
    private Integer credits;
    private Long departmentId;
    private Boolean active;
}
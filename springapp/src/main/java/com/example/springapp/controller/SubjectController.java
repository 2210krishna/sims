package com.example.springapp.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.springapp.dto.SubjectRequest;
import com.example.springapp.dto.SubjectResponse;
import com.example.springapp.service.SubjectService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "http://localhost:3000")
@Tag(name = "Subject", description = "Subject Management APIs")
@SecurityRequirement(name = "Bearer Authentication")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @Operation(summary = "Create Subject")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public SubjectResponse createSubject(@RequestBody SubjectRequest request) {
        return subjectService.createSubject(request);
    }

    @Operation(summary = "Get All Subjects")
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public List<SubjectResponse> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    @Operation(summary = "Get Subject By ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    public SubjectResponse getSubject(@PathVariable Long id) {
        return subjectService.getSubject(id);
    }

    @Operation(summary = "Update Subject")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public SubjectResponse updateSubject(@PathVariable Long id,
                                         @RequestBody SubjectRequest request) {
        return subjectService.updateSubject(id, request);
    }

    @Operation(summary = "Delete Subject")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return "Subject deleted successfully";
    }
}
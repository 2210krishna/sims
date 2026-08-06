package com.example.springapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.springapp.dto.SubjectRequest;
import com.example.springapp.dto.SubjectResponse;
import com.example.springapp.entity.Department;
import com.example.springapp.entity.Subject;
import com.example.springapp.exception.ResourceNotFoundException;
import com.example.springapp.repository.DepartmentRepository;
import com.example.springapp.repository.SubjectRepository;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;
    private final DepartmentRepository departmentRepository;

    public SubjectService(SubjectRepository subjectRepository,
                          DepartmentRepository departmentRepository) {
        this.subjectRepository = subjectRepository;
        this.departmentRepository = departmentRepository;
    }

    public SubjectResponse createSubject(SubjectRequest request) {

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        Subject subject = new Subject();
        subject.setSubjectName(request.getSubjectName());
        subject.setSubjectCode(request.getSubjectCode());
        subject.setCredits(request.getCredits());
        subject.setDepartment(department);
        subject.setActive(request.getActive());

        Subject saved = subjectRepository.save(subject);

        return mapToResponse(saved);
    }

    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public SubjectResponse getSubject(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));

        return mapToResponse(subject);
    }

    public SubjectResponse updateSubject(Long id, SubjectRequest request) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        subject.setSubjectName(request.getSubjectName());
        subject.setSubjectCode(request.getSubjectCode());
        subject.setCredits(request.getCredits());
        subject.setDepartment(department);
        subject.setActive(request.getActive());

        Subject updated = subjectRepository.save(subject);

        return mapToResponse(updated);
    }

    public void deleteSubject(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found"));

        subjectRepository.delete(subject);
    }

    private SubjectResponse mapToResponse(Subject subject) {

        return new SubjectResponse(
                subject.getId(),
                subject.getSubjectName(),
                subject.getSubjectCode(),
                subject.getCredits(),
                subject.getDepartment().getId(),
                subject.getDepartment().getDepartmentName(),
                subject.isActive()
        );
    }
}
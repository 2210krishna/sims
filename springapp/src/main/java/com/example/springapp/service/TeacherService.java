package com.example.springapp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.springapp.dto.TeacherRequest;
import com.example.springapp.dto.TeacherResponse;
import com.example.springapp.entity.Department;
import com.example.springapp.entity.Role;
import com.example.springapp.entity.Teacher;
import com.example.springapp.entity.User;
import com.example.springapp.repository.DepartmentRepository;
import com.example.springapp.repository.TeacherRepository;
import com.example.springapp.repository.UserRepository;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;

    public TeacherService(TeacherRepository teacherRepository,
                          UserRepository userRepository,
                          DepartmentRepository departmentRepository,
                          PasswordEncoder passwordEncoder) {

        this.teacherRepository = teacherRepository;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public TeacherResponse createTeacher(TeacherRequest request) {

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(Role.TEACHER);
        user.setEnabled(true);

        userRepository.save(user);

        Teacher teacher = new Teacher();
        teacher.setUser(user);
        teacher.setName(request.getName());
        teacher.setEmployeeId(request.getEmployeeId());
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setDepartment(department);
        teacher.setActive(true);

        Teacher savedTeacher = teacherRepository.save(teacher);

        return new TeacherResponse(
                savedTeacher.getId(),
                savedTeacher.getName(),
                savedTeacher.getEmployeeId(),
                savedTeacher.getEmail(),
                savedTeacher.getPhone(),
                savedTeacher.getDepartment().getDepartmentName()
        );
    }

    public List<TeacherResponse> getAllTeachers() {

        return teacherRepository.findAll()
                .stream()
                .map(teacher -> new TeacherResponse(
                        teacher.getId(),
                        teacher.getName(),
                        teacher.getEmployeeId(),
                        teacher.getEmail(),
                        teacher.getPhone(),
                        teacher.getDepartment().getDepartmentName()))
                .collect(Collectors.toList());
    }

    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
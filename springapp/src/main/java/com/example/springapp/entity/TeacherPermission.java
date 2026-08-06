package com.example.springapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "teacher_permissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeacherPermission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    @ManyToOne
    @JoinColumn(name = "class_room_id", nullable = false)
    private ClassRoom classRoom;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(nullable = false)
    private boolean canViewStudents = false;

    @Column(nullable = false)
    private boolean canAddStudent = false;

    @Column(nullable = false)
    private boolean canEditStudent = false;

    @Column(nullable = false)
    private boolean canDeleteStudent = false;

    @Column(nullable = false)
    private boolean canTakeAttendance = false;

    @Column(nullable = false)
    private boolean canManageMarks = false;

    @Column(nullable = false)
    private boolean active = true;
}
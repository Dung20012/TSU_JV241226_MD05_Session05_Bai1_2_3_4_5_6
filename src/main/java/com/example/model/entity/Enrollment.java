package com.example.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 1 student - nhiều enrollments
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    // 1 course - nhiều enrollments
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}

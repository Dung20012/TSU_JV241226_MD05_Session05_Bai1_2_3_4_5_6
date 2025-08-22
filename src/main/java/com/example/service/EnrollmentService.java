package com.example.service;

import com.example.model.entity.Enrollment;
import com.example.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public List<Enrollment> getAll() {
        return enrollmentRepository.findAll();
    }

    public Optional<Enrollment> findById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public Enrollment save(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment update(Long id, Enrollment enrollment) {
        return enrollmentRepository.findById(id).map(e -> {
            e.setStudent(enrollment.getStudent());
            e.setCourse(enrollment.getCourse());
            return enrollmentRepository.save(e);
        }).orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found");
        }
        enrollmentRepository.deleteById(id);
    }
}

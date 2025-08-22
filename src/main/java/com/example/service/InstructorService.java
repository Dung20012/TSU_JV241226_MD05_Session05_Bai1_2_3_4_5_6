package com.example.service;

import com.example.model.entity.Instructor;
import com.example.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepository instructorRepository;

    // Lấy tất cả giảng viên
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    // Tìm theo ID
    public Optional<Instructor> getInstructorById(Long id) {
        return instructorRepository.findById(id);
    }

    // Thêm mới
    public Instructor addInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    // Cập nhật
    public Optional<Instructor> updateInstructor(Long id, Instructor instructor) {
        return instructorRepository.findById(id).map(existing -> {
            existing.setName(instructor.getName());
            existing.setEmail(instructor.getEmail());
            existing.setDepartment(instructor.getDepartment());
            return instructorRepository.save(existing);
        });
    }

    // Xóa
    public boolean deleteInstructor(Long id) {
        if (instructorRepository.existsById(id)) {
            instructorRepository.deleteById(id);
            return true;
        }
        return false;
    }
}


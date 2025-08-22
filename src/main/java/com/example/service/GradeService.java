package com.example.service;

import com.example.model.entity.Grade;
import com.example.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GradeService {
    @Autowired
    private GradeRepository gradeRepository;

    public List<Grade> getAll() {
        return gradeRepository.findAll();
    }

    public Optional<Grade> findById(Long id) {
        return gradeRepository.findById(id);
    }

    public Grade save(Grade grade) {
        return gradeRepository.save(grade);
    }

    public Grade update(Long id, Grade grade) {
        return gradeRepository.findById(id).map(g -> {
            g.setStudent(grade.getStudent());
            g.setCourse(grade.getCourse());
            g.setScore(grade.getScore());
            return gradeRepository.save(g);
        }).orElseThrow(() -> new RuntimeException("Grade not found"));
    }

    public void delete(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new RuntimeException("Grade not found");
        }
        gradeRepository.deleteById(id);
    }
}

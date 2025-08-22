package com.example.controller;

import com.example.model.entity.Grade;
import com.example.service.GradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/grades")
public class GradeController {
    @Autowired
    private GradeService gradeService;

    @GetMapping
    public List<Grade> getAll() {
        return gradeService.getAll();
    }

    @PostMapping("/add")
    public Grade add(@RequestBody Grade grade) {
        return gradeService.save(grade);
    }

    @PutMapping("/edit/{id}")
    public Grade update(@PathVariable Long id, @RequestBody Grade grade) {
        return gradeService.update(id, grade);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        gradeService.delete(id);
        return "Grade deleted successfully!";
    }
}

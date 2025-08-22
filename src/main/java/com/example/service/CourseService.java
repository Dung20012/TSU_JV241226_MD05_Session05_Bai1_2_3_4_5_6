package com.example.service;

import com.example.model.entity.Course;
import com.example.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    // Lấy tất cả khóa học
    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }

    // Tìm theo ID
    public Optional<Course> getCourseById(Long id){
        return courseRepository.findById(id);
    }

    // Thêm mới
    public Course addCourse(Course course){
        return courseRepository.save(course);
    }

    // Cập nhật
    public Optional<Course> updateCourse(Long id, Course course){
        return courseRepository.findById(id).map(existing -> {
            existing.setCourseName(course.getCourseName());
            existing.setDescription(course.getDescription());
            existing.setDuration(course.getDuration());
            return courseRepository.save(existing);
        });
    }

    // Xóa
    public boolean deleteCourse(Long id){
        if(courseRepository.existsById(id)){
            courseRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

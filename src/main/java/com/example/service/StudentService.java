package com.example.service;

import com.example.model.entity.Student;
import com.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    // Lấy danh ách tất cả sinh viên
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    // Tìm sinh viên theo ID
    public Optional<Student> getStudentById(Long id){
        return studentRepository.findById(id);
    }

    // Thêm mới sinh viên
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }

    // Cập nhật sinh viên
    public Optional<Student> updateStudent(Long id, Student student) {
        return studentRepository.findById(id).map(existing -> {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setPhoneNumber(student.getPhoneNumber());
            return studentRepository.save(existing);
        });
    }

    // Xóa sinh viên
    public boolean deleteStudentById(Long id){
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

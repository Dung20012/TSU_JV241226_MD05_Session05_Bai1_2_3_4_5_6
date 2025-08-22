package com.example.controller;

import com.example.model.entity.Department;
import com.example.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    // Lấy danh sách
    @GetMapping
    public List<Department> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    // Thêm mới
    @PostMapping("/add")
    public Department addDepartment(@RequestBody Department department){
        return departmentService.addDepartment(department);
    }

    // Cập nhật
    @PutMapping("/edit/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id,
                                                       @RequestBody Department department){
        Department updatedDepartment = departmentService.updateDepartment(id, department);
        if(updatedDepartment != null){
            return ResponseEntity.ok(updatedDepartment);
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    // Xóa
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id){
        boolean deleted = departmentService.deleteDepartment(id);
        if(deleted){
            return ResponseEntity.ok("Deleted successfully");
        }else  {
            return ResponseEntity.notFound().build();
        }
    }
}

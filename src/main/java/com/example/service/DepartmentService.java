package com.example.service;

import com.example.model.entity.Department;
import com.example.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }

    public Department addDepartment(Department department){
        return departmentRepository.save(department);
    }

    public Department updateDepartment(Long id, Department department){
        Department existing = departmentRepository.findById(id).orElse(null);
        if (existing != null){
            existing.setDepartmentName(department.getDepartmentName());
            existing.setDescription(department.getDescription());
            return departmentRepository.save(existing);
        }
        return null;
    }

    public boolean deleteDepartment(Long id){
        if (departmentRepository.existsById(id)){
            departmentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

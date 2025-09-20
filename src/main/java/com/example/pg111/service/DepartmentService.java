package com.example.pg111.service;

import com.example.pg111.entity.Department;
import com.example.pg111.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    public List<Department> getAllActiveDepartments() {
        return departmentRepository.findByIsActiveTrue();
    }
    
    public long getActiveDepartmentCount() {
        return departmentRepository.findByIsActiveTrue().size();
    }
    
    public Optional<Department> findById(Long id) {
        return departmentRepository.findById(id);
    }
    
    public Department save(Department department) {
        return departmentRepository.save(department);
    }
    
    public void deleteById(Long id) {
        departmentRepository.deleteById(id);
    }
}
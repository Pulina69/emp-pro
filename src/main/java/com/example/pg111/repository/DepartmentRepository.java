package com.example.pg111.repository;

import com.example.pg111.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    
    // Find department by name
    Optional<Department> findByDepartmentName(String departmentName);
    
    // Find departments containing name (case insensitive)
    List<Department> findByDepartmentNameContainingIgnoreCase(String name);
    
    // Find all active departments
    List<Department> findByIsActiveTrue();
    
    // Find departments by location
    List<Department> findByLocation(String location);
    
    // Check if department name exists
    boolean existsByDepartmentName(String departmentName);
}
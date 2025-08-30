package com.example.pg111.repository;

import com.example.pg111.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    // Find employee by employee code
    Optional<Employee> findByEmployeeCode(String employeeCode);
    
    // Find employee by email
    Optional<Employee> findByEmail(String email);
    
    // Find all active employees
    List<Employee> findByIsActiveTrue();
    
    // Find employees by department
    @Query("SELECT e FROM Employee e WHERE e.department.departmentId = :departmentId")
    List<Employee> findByDepartmentId(Long departmentId);
    
    // Find employees by position
    List<Employee> findByPosition(String position);
    
    // Find employees by manager
    @Query("SELECT e FROM Employee e WHERE e.manager.employeeId = :managerId")
    List<Employee> findByManagerId(Long managerId);
    
    // Find employees by name (case insensitive)
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
           "LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> findByNameContaining(String name);
    
    // Count total active employees
    long countByIsActiveTrue();
    
    // Find employees with salary range
    @Query("SELECT e FROM Employee e WHERE e.basicSalary BETWEEN :minSalary AND :maxSalary")
    List<Employee> findByBasicSalaryBetween(Double minSalary, Double maxSalary);
    
    // Find employees by employment type
    List<Employee> findByEmploymentType(String employmentType);
    
    // Check if employee code exists
    boolean existsByEmployeeCode(String employeeCode);
    
    // Check if email exists
    boolean existsByEmail(String email);
}

package com.example.pg111.repository;

import com.example.pg111.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    // Find employee by email through employee details
    @Query("SELECT e FROM Employee e WHERE e.employeeDetails.email = :email")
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
    
    // Find employees by name (case insensitive) through employee details
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.employeeDetails.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
           "LOWER(e.employeeDetails.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> findByNameContaining(String name);
    
    // Count total active employees
    long countByIsActiveTrue();
    
    // Find employees with salary range
    @Query("SELECT e FROM Employee e WHERE e.basicSalary BETWEEN :minSalary AND :maxSalary")
    List<Employee> findByBasicSalaryBetween(BigDecimal minSalary, BigDecimal maxSalary);
    
    // Find employees by employment type
    List<Employee> findByEmploymentType(String employmentType);
    
    // Check if email exists through employee details
    @Query("SELECT COUNT(e) > 0 FROM Employee e WHERE e.employeeDetails.email = :email")
    boolean existsByEmail(String email);
    
    // Find employee by employee details ID
    Optional<Employee> findByEmployeeDetailsEmployeeDetailsId(Long employeeDetailsId);
}

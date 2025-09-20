package com.example.pg111.service;

import com.example.pg111.entity.Employee;
import com.example.pg111.entity.EmployeeDetails;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.EmployeeDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private EmployeeDetailsRepository employeeDetailsRepository;
    
    // Create new employee
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    
    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    // Get all active employees
    public List<Employee> getAllActiveEmployees() {
        return employeeRepository.findByIsActiveTrue();
    }
    
    // Find employee by ID
    public Optional<Employee> findById(Long id) {
        return employeeRepository.findById(id);
    }
    
    // Find employee by email
    public Optional<Employee> findByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }
    
    // Search employees by name
    public List<Employee> searchByName(String name) {
        return employeeRepository.findByNameContaining(name);
    }
    
    // Get employees by department
    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }
    
    // Get employees by manager
    public List<Employee> getEmployeesByManager(Long managerId) {
        return employeeRepository.findByManagerId(managerId);
    }
    
    // Update employee
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    
    // Activate/Deactivate employee
    public void toggleEmployeeStatus(Long employeeId) {
        Optional<Employee> employeeOpt = employeeRepository.findById(employeeId);
        if (employeeOpt.isPresent()) {
            Employee employee = employeeOpt.get();
            employee.setIsActive(!employee.getIsActive());
            employeeRepository.save(employee);
        }
    }
    
    // Delete employee (soft delete)
    public void deleteEmployee(Long employeeId) {
        Optional<Employee> employeeOpt = employeeRepository.findById(employeeId);
        if (employeeOpt.isPresent()) {
            Employee employee = employeeOpt.get();
            employee.setIsActive(false);
            employeeRepository.save(employee);
        }
    }
    
    // Get employee count
    public long getActiveEmployeeCount() {
        return employeeRepository.countByIsActiveTrue();
    }
    
    // Check if email exists
    public boolean existsByEmail(String email) {
        return employeeRepository.existsByEmail(email);
    }
    
    // Get employees by salary range
    public List<Employee> getEmployeesBySalaryRange(BigDecimal minSalary, BigDecimal maxSalary) {
        return employeeRepository.findByBasicSalaryBetween(minSalary, maxSalary);
    }
    
    // Get employees by employment type
    public List<Employee> getEmployeesByType(String employmentType) {
        return employeeRepository.findByEmploymentType(employmentType);
    }
}

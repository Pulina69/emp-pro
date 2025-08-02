package com.example.emppro.service;

import com.example.emppro.model.Employee;
import com.example.emppro.model.EmployeeStatus;
import com.example.emppro.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
    
    public Optional<Employee> getEmployeeByEmployeeId(String employeeId) {
        return employeeRepository.findByEmployeeId(employeeId);
    }
    
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    public List<Employee> searchEmployees(String searchTerm) {
        return employeeRepository.findByFirstNameContainingOrLastNameContaining(searchTerm, searchTerm);
    }
    
    public long getTotalEmployees() {
        return employeeRepository.count();
    }
    
    public long getActiveEmployees() {
        return employeeRepository.findByStatus(EmployeeStatus.ACTIVE).size();
    }
}

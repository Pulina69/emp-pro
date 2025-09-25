package com.example.pg111.service;

import com.example.pg111.model.Employee;
import com.example.pg111.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() { return employeeRepository.findAll(); }

    public Optional<Employee> getEmployee(String id) { return employeeRepository.findById(id); }

    public boolean exists(String id) { return employeeRepository.existsById(id); }

    public Employee save(Employee e) { return employeeRepository.save(e); }

    public void delete(String id) { employeeRepository.deleteById(id); }
}

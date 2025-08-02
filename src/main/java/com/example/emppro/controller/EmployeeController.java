package com.example.emppro.controller;

import com.example.emppro.model.Employee;
import com.example.emppro.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    
    @GetMapping("/empid/{employeeId}")
    public Employee getEmployeeByEmployeeId(@PathVariable String employeeId) {
        return employeeService.getEmployeeByEmployeeId(employeeId)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
    }
    
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }
    
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        employee.setId(id);
        return employeeService.saveEmployee(employee);
    }
    
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }
    
    @GetMapping("/department/{department}")
    public List<Employee> getEmployeesByDepartment(@PathVariable String department) {
        return employeeService.getEmployeesByDepartment(department);
    }
    
    @GetMapping("/search/{searchTerm}")
    public List<Employee> searchEmployees(@PathVariable String searchTerm) {
        return employeeService.searchEmployees(searchTerm);
    }
    
    @GetMapping("/stats/total")
    public long getTotalEmployees() {
        return employeeService.getTotalEmployees();
    }
    
    @GetMapping("/stats/active")
    public long getActiveEmployees() {
        return employeeService.getActiveEmployees();
    }
}

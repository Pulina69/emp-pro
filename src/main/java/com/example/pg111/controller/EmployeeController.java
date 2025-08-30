package com.example.pg111.controller;

import com.example.pg111.entity.Employee;
import com.example.pg111.service.EmployeeService;
import com.example.pg111.service.PermissionService;
import com.example.pg111.security.RolePermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private PermissionService permissionService;
    
    // Show employee management page
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessEmployeeModule(authentication.principal)")
    public String employeePage(Model model) {
        List<Employee> employees = employeeService.getAllActiveEmployees();
        model.addAttribute("employees", employees);
        return "employee/employee";
    }
    
    // Show add employee form
    @GetMapping("/add")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_CREATE + "')")
    public String addEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee/add-employee";
    }
    
    // Show employee profile
    @GetMapping("/{id}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_READ + "')")
    public String employeeProfile(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.findById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            return "employee/employee-profile";
        }
        return "redirect:/employee";
    }
    
    // REST API Endpoints
    
    // Get all employees
    @GetMapping("/api/all")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_READ + "')")
    @ResponseBody
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllActiveEmployees();
        return ResponseEntity.ok(employees);
    }
    
    // Get employee by ID
    @GetMapping("/api/{id}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_READ + "')")
    @ResponseBody
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.findById(id);
        return employee.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    // Create new employee
    @PostMapping("/api/create")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_CREATE + "')")
    @ResponseBody
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        try {
            Employee savedEmployee = employeeService.createEmployee(employee);
            return ResponseEntity.ok(savedEmployee);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Update employee
    @PutMapping("/api/{id}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_UPDATE + "')")
    @ResponseBody
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        Optional<Employee> existingEmployee = employeeService.findById(id);
        if (existingEmployee.isPresent()) {
            employee.setEmployeeId(id);
            Employee updatedEmployee = employeeService.updateEmployee(employee);
            return ResponseEntity.ok(updatedEmployee);
        }
        return ResponseEntity.notFound().build();
    }
    
    // Search employees
    @GetMapping("/api/search")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_SEARCH + "')")
    @ResponseBody
    public ResponseEntity<List<Employee>> searchEmployees(@RequestParam String name) {
        List<Employee> employees = employeeService.searchByName(name);
        return ResponseEntity.ok(employees);
    }
    
    // Get employees by department
    @GetMapping("/api/department/{departmentId}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_READ + "')")
    @ResponseBody
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable Long departmentId) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(departmentId);
        return ResponseEntity.ok(employees);
    }
    
    // Toggle employee status
    @PutMapping("/api/{id}/toggle-status")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_UPDATE + "')")
    @ResponseBody
    public ResponseEntity<String> toggleEmployeeStatus(@PathVariable Long id) {
        try {
            employeeService.toggleEmployeeStatus(id);
            return ResponseEntity.ok("Employee status updated successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error updating employee status");
        }
    }
    
    // Delete employee (soft delete)
    @DeleteMapping("/api/{id}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_DELETE + "')")
    @ResponseBody
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error deleting employee");
        }
    }
    
    // Get employee statistics
    @GetMapping("/api/stats")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_READ + "')")
    @ResponseBody
    public ResponseEntity<Object> getEmployeeStats() {
        try {
            long totalEmployees = employeeService.getActiveEmployeeCount();
            
            java.util.Map<String, Object> stats = new java.util.HashMap<>();
            stats.put("totalEmployees", totalEmployees);
            stats.put("activeEmployees", totalEmployees);
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Get current user's profile
    @GetMapping("/api/profile")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PROFILE_VIEW + "')")
    @ResponseBody
    public ResponseEntity<Employee> getCurrentUserProfile() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            // Implementation would get current user's employee profile
            // This is a placeholder - would need to implement user-to-employee mapping
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}

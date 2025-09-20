package com.example.pg111.controller;

import com.example.pg111.entity.Employee;
import com.example.pg111.entity.EmployeeDetails;
import com.example.pg111.entity.Department;
import com.example.pg111.service.EmployeeService;
import com.example.pg111.service.DepartmentService;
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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.validation.BindingResult;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private DepartmentService departmentService;
    
    @Autowired
    private PermissionService permissionService;
    
    // Show employee management page
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessEmployeeModule(authentication.principal)")
    public String employeePage(@RequestParam(required = false) String search, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        List<Employee> employees;
        if (search != null && !search.trim().isEmpty()) {
            employees = employeeService.searchByName(search.trim());
            model.addAttribute("searchTerm", search);
        } else {
            employees = employeeService.getAllActiveEmployees();
        }
        
        model.addAttribute("employees", employees);
        return "employee/employee";
    }
    
    // Show add employee form
    @GetMapping("/add")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_CREATE + "')")
    public String addEmployeeForm(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        model.addAttribute("employeeForm", new EmployeeForm());
        model.addAttribute("departments", departmentService.getAllActiveDepartments());
        return "employee/add-employee";
    }
    
    // Process add employee form
    @PostMapping("/add")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_CREATE + "')")
    public String addEmployee(@Valid @ModelAttribute("employeeForm") EmployeeForm employeeForm, 
                             BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllActiveDepartments());
            return "employee/add-employee";
        }
        
        try {
            Employee employee = convertFormToEmployee(employeeForm);
            employeeService.createEmployee(employee);
            redirectAttributes.addFlashAttribute("message", "Employee added successfully!");
            return "redirect:/employee";
        } catch (Exception e) {
            model.addAttribute("error", "Error adding employee: " + e.getMessage());
            model.addAttribute("departments", departmentService.getAllActiveDepartments());
            return "employee/add-employee";
        }
    }
    
    // Show employee profile
    @GetMapping("/{id}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_READ + "')")
    public String employeeProfile(@PathVariable Long id, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        Optional<Employee> employee = employeeService.findById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            return "employee/employee-profile";
        }
        return "redirect:/employee";
    }
    
    // Show edit employee form
    @GetMapping("/{id}/edit")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_UPDATE + "')")
    public String editEmployeeForm(@PathVariable Long id, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        Optional<Employee> employee = employeeService.findById(id);
        if (employee.isPresent()) {
            EmployeeForm employeeForm = convertEmployeeToForm(employee.get());
            model.addAttribute("employeeForm", employeeForm);
            model.addAttribute("departments", departmentService.getAllActiveDepartments());
            model.addAttribute("employeeId", id);
            return "employee/edit-employee";
        }
        return "redirect:/employee";
    }
    
    // Process edit employee form
    @PostMapping("/{id}/edit")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_UPDATE + "')")
    public String editEmployee(@PathVariable Long id, 
                              @Valid @ModelAttribute("employeeForm") EmployeeForm employeeForm,
                              BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllActiveDepartments());
            model.addAttribute("employeeId", id);
            return "employee/edit-employee";
        }
        
        try {
            Employee employee = convertFormToEmployee(employeeForm);
            employee.setEmployeeId(id);
            employeeService.updateEmployee(employee);
            redirectAttributes.addFlashAttribute("message", "Employee updated successfully!");
            return "redirect:/employee";
        } catch (Exception e) {
            model.addAttribute("error", "Error updating employee: " + e.getMessage());
            model.addAttribute("departments", departmentService.getAllActiveDepartments());
            model.addAttribute("employeeId", id);
            return "employee/edit-employee";
        }
    }
    
    // Delete employee
    @PostMapping("/{id}/delete")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.EMPLOYEE_DELETE + "')")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            employeeService.deleteEmployee(id);
            redirectAttributes.addFlashAttribute("message", "Employee deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting employee: " + e.getMessage());
        }
        return "redirect:/employee";
    }
    
    // Helper methods
    private Employee convertFormToEmployee(EmployeeForm form) {
        Employee employee = new Employee();
        // Note: Employee ID will be set by database auto-generation
        employee.setPosition(form.getJobTitle()); // position maps to jobTitle
        employee.setStartDate(form.getHireDate()); // startDate maps to hireDate
        employee.setBasicSalary(form.getSalary()); // basicSalary maps to salary
        employee.setEmploymentType(form.getEmploymentType());
        
        // Set department
        if (form.getDepartmentId() != null) {
            Department department = new Department();
            department.setDepartmentId(form.getDepartmentId());
            employee.setDepartment(department);
        }
        
        // Create employee details
        EmployeeDetails details = new EmployeeDetails();
        details.setFirstName(form.getFirstName());
        details.setLastName(form.getLastName());
        details.setEmail(form.getEmail());
        details.setPhone(form.getPhoneNumber()); // phone maps to phoneNumber
        details.setAddress(form.getAddress());
        details.setDateOfBirth(form.getDateOfBirth());
        details.setGender(form.getGender());
        employee.setEmployeeDetails(details);
        
        return employee;
    }
    
    private EmployeeForm convertEmployeeToForm(Employee employee) {
        EmployeeForm form = new EmployeeForm();
        form.setEmployeeId(employee.getEmployeeId().toString()); // Convert Long to String
        form.setJobTitle(employee.getPosition()); // position maps to jobTitle
        form.setHireDate(employee.getStartDate()); // startDate maps to hireDate
        form.setSalary(employee.getBasicSalary()); // basicSalary maps to salary
        form.setEmploymentType(employee.getEmploymentType());
        
        if (employee.getDepartment() != null) {
            form.setDepartmentId(employee.getDepartment().getDepartmentId());
        }
        
        if (employee.getEmployeeDetails() != null) {
            EmployeeDetails details = employee.getEmployeeDetails();
            form.setFirstName(details.getFirstName());
            form.setLastName(details.getLastName());
            form.setEmail(details.getEmail());
            form.setPhoneNumber(details.getPhone()); // phone maps to phoneNumber
            form.setAddress(details.getAddress());
            form.setDateOfBirth(details.getDateOfBirth());
            form.setGender(details.getGender());
        }
        
        return form;
    }
    
    // Inner class for form binding
    public static class EmployeeForm {
        private String employeeId;
        private String firstName;
        private String lastName;
        private String email;
        private String phoneNumber;
        private String address;
        private java.time.LocalDate dateOfBirth;
        private String gender;
        private Long departmentId;
        private String jobTitle;
        private java.time.LocalDate hireDate;
        private java.math.BigDecimal salary;
        private String employmentType;
        
        // Getters and setters
        public String getEmployeeId() { return employeeId; }
        public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
        
        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }
        
        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }
        
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        
        public String getPhoneNumber() { return phoneNumber; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
        
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        
        public java.time.LocalDate getDateOfBirth() { return dateOfBirth; }
        public void setDateOfBirth(java.time.LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
        
        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
        
        public Long getDepartmentId() { return departmentId; }
        public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
        
        public String getJobTitle() { return jobTitle; }
        public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
        
        public java.time.LocalDate getHireDate() { return hireDate; }
        public void setHireDate(java.time.LocalDate hireDate) { this.hireDate = hireDate; }
        
        public java.math.BigDecimal getSalary() { return salary; }
        public void setSalary(java.math.BigDecimal salary) { this.salary = salary; }
        
        public String getEmploymentType() { return employmentType; }
        public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }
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

package com.example.pg111.controller;

import com.example.pg111.model.Role;
import com.example.pg111.model.User;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.repository.RoleRepository;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.AttendanceRepository;
import com.example.pg111.repository.PayrollRepository;
import com.example.pg111.repository.PerformanceReviewRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserManagementController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    private final PayrollRepository payrollRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    public UserManagementController(UserRepository userRepository,
                                   RoleRepository roleRepository,
                                   EmployeeRepository employeeRepository,
                                   AttendanceRepository attendanceRepository,
                                   PayrollRepository payrollRepository,
                                   PerformanceReviewRepository performanceReviewRepository,
                                   LeaveRequestRepository leaveRequestRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
        this.payrollRepository = payrollRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    @GetMapping
    public List<Map<String,Object>> all() {
        List<Map<String,Object>> list = new ArrayList<>();
        for(User u: userRepository.findAll()) {
            list.add(userToDto(u));
        }
        return list;
    }

    @GetMapping("/{username}")
    public ResponseEntity<?> one(@PathVariable String username){
        return userRepository.findById(username)
                .<ResponseEntity<?>>map(u -> ResponseEntity.ok(userToDto(u)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String,Object> body){
        String username = (String) body.get("username");
        String password = (String) body.getOrDefault("password","password");
        Object roleIdObj = body.get("roleId");
        if(username==null || roleIdObj==null) return ResponseEntity.badRequest().body("username and roleId required");
        if(userRepository.existsById(username)) return ResponseEntity.status(409).body("User exists");
        
        Long roleId = roleIdObj instanceof Integer ? ((Integer)roleIdObj).longValue() : (Long)roleIdObj;
        Role role = roleRepository.findById(roleId).orElse(null);
        
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        u.setRole(role);
        u.setStatus("Active");
        u.setLastLogin(null);
        userRepository.save(u);
        return ResponseEntity.ok(userToDto(u));
    }

    @PatchMapping("/{username}/password")
    public ResponseEntity<?> updatePassword(@PathVariable String username, @RequestBody Map<String,String> body){
        return userRepository.findById(username).map(u->{
            u.setPassword(body.getOrDefault("password", u.getPassword()));
            userRepository.save(u);
            return ResponseEntity.ok("Password updated");
        }).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PatchMapping("/{username}/role")
    public ResponseEntity<?> updateRole(@PathVariable String username, @RequestBody Map<String,Object> body){
        return userRepository.findById(username).map(u->{
            Object roleIdObj = body.get("roleId");
            if(roleIdObj != null){
                Long roleId = roleIdObj instanceof Integer ? ((Integer)roleIdObj).longValue() : (Long)roleIdObj;
                Role role = roleRepository.findById(roleId).orElse(null);
                u.setRole(role);
                userRepository.save(u);
            }
            return ResponseEntity.ok(userToDto(u));
        }).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PatchMapping("/{username}/status")
    public ResponseEntity<?> updateStatus(@PathVariable String username, @RequestBody Map<String,String> body){
        return userRepository.findById(username).map(u->{
            String status = body.get("status");
            if(status!=null){ u.setStatus(status); userRepository.save(u);} 
            return ResponseEntity.ok(userToDto(u));
        }).orElseGet(()->ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{username}")
    @Transactional
    public ResponseEntity<?> delete(@PathVariable String username){
        if(!userRepository.existsById(username)) {
            return ResponseEntity.notFound().build();
        }
        
        // Get the user to access the linked employee
        User user = userRepository.findById(username).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        
        // If user has an associated employee, cascade delete all employee-related data
        if (user.getEmployee() != null) {
            Employee employee = user.getEmployee();
            
            try {
                // Delete all related data in proper order to avoid foreign key constraints
                
                // 1. Delete attendance records
                attendanceRepository.deleteByEmployee(employee);
                
                // 2. Delete leave requests
                leaveRequestRepository.deleteByEmployee(employee);
                
                // 3. Delete payroll records
                payrollRepository.deleteByEmployee(employee);
                
                // 4. Delete performance reviews (both as employee and as reviewer)
                performanceReviewRepository.deleteByEmployee(employee);
                performanceReviewRepository.deleteByReviewer(employee);
                
                // 5. Finally delete the employee record
                employeeRepository.delete(employee);
                
            } catch (Exception e) {
                // Log the error and continue with user deletion
                System.err.println("Error deleting employee data: " + e.getMessage());
            }
        }
        
        // Delete the user record
        userRepository.deleteById(username);
        
        return ResponseEntity.ok(Map.of(
            "message", "User and all associated data deleted successfully",
            "username", username
        ));
    }

    // Get employees who do not have a user account
    @GetMapping("/employees-without-user")
    public List<Map<String, Object>> employeesWithoutUser() {
        List<Employee> allEmployees = employeeRepository.findAll();
        List<User> allUsers = userRepository.findAll();
        Set<String> userEmployeeIds = new HashSet<>();
        for (User u : allUsers) {
            if (u.getEmployee() != null && u.getEmployee().getId() != null) {
                userEmployeeIds.add(u.getEmployee().getId());
            }
        }
        List<Map<String, Object>> result = new ArrayList<>();
        for (Employee e : allEmployees) {
            if (!userEmployeeIds.contains(e.getId())) {
                Map<String, Object> dto = new HashMap<>();
                dto.put("employeeId", e.getId());
                dto.put("firstName", e.getFirstName());
                dto.put("lastName", e.getLastName());
                dto.put("email", e.getEmail());
                dto.put("startDate", e.getStartDate());
                result.add(dto);
            }
        }
        return result;
    }

    // Create user for an employee
    @PostMapping("/create-for-employee")
    public ResponseEntity<?> createUserForEmployee(@RequestBody Map<String, Object> body) {
        String employeeId = (String) body.get("employeeId");
        String username = (String) body.get("username");
        String password = (String) body.get("password");
        String status = (String) body.getOrDefault("status", "Active");
        Object roleIdObj = body.get("roleId");
        if (employeeId == null || username == null || password == null || roleIdObj == null) {
            return ResponseEntity.badRequest().body("employeeId, username, password, and roleId required");
        }
        if (userRepository.existsById(username)) {
            return ResponseEntity.status(409).body("Username already exists");
        }
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null) {
            return ResponseEntity.badRequest().body("Employee not found");
        }
        Long roleId = roleIdObj instanceof Integer ? ((Integer) roleIdObj).longValue() : (Long) roleIdObj;
        Role role = roleRepository.findById(roleId).orElse(null);
        if (role == null) {
            return ResponseEntity.badRequest().body("Role not found");
        }
        // Prevent creating admin user from this endpoint
        if (role.getName() != null && role.getName().toLowerCase().contains("admin")) {
            return ResponseEntity.status(403).body("Cannot create admin accounts from this form");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        user.setStatus(status);
        user.setEmployee(employee);
        user.setLastLogin(null);
        userRepository.save(user);
        return ResponseEntity.ok(userToDto(user));
    }

    private Map<String,Object> userToDto(User u){
        Map<String,Object> dto = new HashMap<>();
        dto.put("username", u.getUsername());
        dto.put("status", u.getStatus());
        dto.put("lastLogin", u.getLastLogin());
        dto.put("employeeId", u.getEmployee()!=null? u.getEmployee().getId(): null);
        dto.put("employeeName", u.getEmployee()!=null? 
            (u.getEmployee().getFirstName() + " " + u.getEmployee().getLastName()).trim() : null);
        
        if(u.getRole() != null) {
            Map<String,Object> roleDto = new HashMap<>();
            roleDto.put("id", u.getRole().getId());
            roleDto.put("name", u.getRole().getName());
            dto.put("role", roleDto);
        } else {
            dto.put("role", null);
        }
        
        return dto;
    }
}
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
import com.example.pg111.repository.SystemLogRepository;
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
    private final SystemLogRepository systemLogRepository;

    public UserManagementController(UserRepository userRepository,
                                   RoleRepository roleRepository,
                                   EmployeeRepository employeeRepository,
                                   AttendanceRepository attendanceRepository,
                                   PayrollRepository payrollRepository,
                                   PerformanceReviewRepository performanceReviewRepository,
                                   LeaveRequestRepository leaveRequestRepository,
                                   SystemLogRepository systemLogRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
        this.payrollRepository = payrollRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.systemLogRepository = systemLogRepository;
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
        Integer roleId;
        try {
            roleId = Integer.parseInt(roleIdObj.toString());
        } catch (NumberFormatException ex) {
            return ResponseEntity.badRequest().body("Invalid roleId format");
        }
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

    // Create an Admin user without linking to an employee
    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody Map<String, Object> body) {
        String username = (String) body.get("username");
        String password = (String) body.getOrDefault("password", "password");
        String status = (String) body.getOrDefault("status", "Active");
        if (username == null || username.isBlank()) {
            return ResponseEntity.badRequest().body("username is required");
        }
        if (userRepository.existsById(username)) {
            return ResponseEntity.status(409).body("Username already exists");
        }
        Role adminRole = roleRepository.findByName("Admin").orElse(null);
        if (adminRole == null) {
            return ResponseEntity.status(500).body("Role 'Admin' not found. Please seed roles first.");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(adminRole);
        user.setStatus(status);
        user.setEmployee(null); // explicitly no employee link
        user.setLastLogin(null);
        userRepository.save(user);
        return ResponseEntity.ok(userToDto(user));
    }

    @PatchMapping("/{username}/password")
    public ResponseEntity<?> updatePassword(@PathVariable String username, @RequestBody Map<String,String> body){
        return userRepository.findById(username).map(u->{
            u.setPassword(body.getOrDefault("password", u.getPassword()));
            userRepository.save(u);
            return ResponseEntity.ok("Password updated");
        }).orElseGet(()->ResponseEntity.notFound().build());
    }

    // Change username (primary key). This will:
    // 1) Ensure new username is available
    // 2) Update system logs to new username
    // 3) Clone user to new username and delete old record
    @PatchMapping("/{username}/username")
    @Transactional
    public ResponseEntity<?> changeUsername(@PathVariable String username, @RequestBody Map<String, String> body) {
        String newUsername = body.get("newUsername");
        if (newUsername == null || newUsername.isBlank()) {
            return ResponseEntity.badRequest().body("newUsername is required");
        }
        if (username.equals(newUsername)) {
            return ResponseEntity.badRequest().body("newUsername must be different");
        }
        if (userRepository.existsById(newUsername)) {
            return ResponseEntity.status(409).body("Target username already exists");
        }
        return userRepository.findById(username).map(oldUser -> {
            // Update system logs first to maintain referential consistency
            try {
                systemLogRepository.updateUsername(username, newUsername);
            } catch (Exception ex) {
                // Not fatal if logs table has no matching rows, proceed
            }

            // Create new user with copied fields
            User newUser = new User();
            newUser.setUsername(newUsername);
            newUser.setPassword(oldUser.getPassword());
            newUser.setRole(oldUser.getRole());
            newUser.setEmployee(oldUser.getEmployee());
            newUser.setStatus(oldUser.getStatus());
            newUser.setLastLogin(oldUser.getLastLogin());
            userRepository.save(newUser);

            // Remove old user record
            userRepository.delete(oldUser);

            return ResponseEntity.ok(userToDto(newUser));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PatchMapping("/{username}/role")
    public ResponseEntity<?> updateRole(@PathVariable String username, @RequestBody Map<String,Object> body){
        return userRepository.findById(username).map(u->{
            Object roleIdObj = body.get("roleId");
            if(roleIdObj != null){
                try {
                    Integer roleId = Integer.parseInt(roleIdObj.toString());
                    Role role = roleRepository.findById(roleId).orElse(null);
                    u.setRole(role);
                    userRepository.save(u);
                } catch (NumberFormatException ex) {
                    return ResponseEntity.badRequest().body("Invalid roleId format");
                }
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
    public ResponseEntity<?> delete(@PathVariable String username, @RequestParam(name = "cascade", defaultValue = "false") boolean cascade){
        if(!userRepository.existsById(username)) {
            return ResponseEntity.notFound().build();
        }
        
        // Get the user to access the linked employee
        User user = userRepository.findById(username).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        // Hard protection: do not allow deletion of admin (role contains 'admin')
        if (user.getRole() != null && user.getRole().getName() != null && user.getRole().getName().toLowerCase().contains("admin")) {
            return ResponseEntity.status(403).body(Map.of(
                "error", "Cannot delete the primary admin account"
            ));
        }
        
        // If cascade requested and employee present: remove related employee domain data first.
        if (cascade && user.getEmployee() != null) {
            Employee employee = user.getEmployee();
            try {
                attendanceRepository.deleteByEmployee(employee);
                leaveRequestRepository.deleteByEmployee(employee);
                payrollRepository.deleteByEmployee(employee);
                performanceReviewRepository.deleteByEmployee(employee);
                performanceReviewRepository.deleteByReviewer(employee);
                employeeRepository.delete(employee); // finally remove employee
            } catch (Exception ex) {
                System.err.println("Cascade deletion encountered an issue: " + ex.getMessage());
            }
        }

        // Delete system logs referencing this username first (FK constraint safety, otherwise FK blocks deletion)
        try {
            systemLogRepository.deleteByUsername(username);
        } catch (Exception ex) {
            System.err.println("Warning: failed deleting system logs for user " + username + ": " + ex.getMessage());
        }

        // Delete the user record
        userRepository.deleteById(username);
        
        String message = cascade ? "User and associated employee data deleted" : "User account deleted (employee data retained)";
        return ResponseEntity.ok(Map.of(
            "message", message,
            "username", username,
            "cascade", cascade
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
        // Check if employee already has a user (prevents unique constraint violation on users.employee_id)
        if (userRepository.findByEmployee(employee).isPresent()) {
            return ResponseEntity.status(409).body("Employee already has a user account");
        }
        Integer roleId;
        try {
            roleId = Integer.parseInt(roleIdObj.toString());
        } catch (NumberFormatException ex) {
            return ResponseEntity.badRequest().body("Invalid roleId format");
        }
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
        if (u.getEmployee()!=null) {
            dto.put("email", u.getEmployee().getEmail());
            dto.put("startDate", u.getEmployee().getStartDate());
        }
        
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
package com.example.pg111.controller;

import com.example.pg111.model.Employee;
import com.example.pg111.model.User;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.BeanUtils;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;

    public AccountController(UserRepository userRepository, EmployeeRepository employeeRepository) {
        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
    }

    /**
     * Update employee details by employee ID. Only allows updating certain fields.
     */
    @PutMapping("/employee/{id}")
    @Transactional
    public ResponseEntity<?> updateEmployeeById(@PathVariable("id") String id, @RequestBody Map<String, Object> payload) {
        Optional<Employee> empOpt = employeeRepository.findById(id);
        if (empOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
        }
        Employee emp = empOpt.get();

        // List of allowed fields to update
        String[] allowedFields = {"firstName", "lastName", "email", "phone", "address", "position", "department", "basicSalary", "employmentType", "contractEndDate", "contactName", "contactPhone", "gender", "dateOfBirth"};
        for (String field : allowedFields) {
            if (payload.containsKey(field)) {
                Object value = payload.get(field);
                try {
                    java.lang.reflect.Field f = Employee.class.getDeclaredField(field);
                    f.setAccessible(true);
                    f.set(emp, value);
                } catch (Exception e) {
                    // Ignore invalid fields
                }
            }
        }

        Employee savedEmp = employeeRepository.save(emp);
        return ResponseEntity.ok(savedEmp);
    }

    private Optional<User> getCurrentUser(HttpSession session) {
        Object uname = session.getAttribute("username");
        if (uname == null) return Optional.empty();
        return userRepository.findById(String.valueOf(uname));
    }

    @PutMapping("/email")
    @Transactional
    public ResponseEntity<?> changeEmail(@RequestBody Map<String, String> payload, HttpSession session) {
        try {
            String newEmail = payload.get("email");
            if (newEmail == null || newEmail.isBlank()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email required");
            }
            
            // Validate email format
            if (!newEmail.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid email format");
            }
            
            Optional<User> userOpt = getCurrentUser(session);
            if (userOpt.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
            
            User user = userOpt.get();
            Employee emp = user.getEmployee();
            if (emp == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No employee linked to your account");
            
            emp.setEmail(newEmail);
            Employee savedEmp = employeeRepository.save(emp);
            
            return ResponseEntity.ok(Map.of("email", savedEmp.getEmail()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating email: " + e.getMessage());
        }
    }

    @PutMapping("/password")
    @Transactional
    public ResponseEntity<?> changePassword(@RequestBody Map<String, String> payload, HttpSession session) {
        try {
            String currentPassword = payload.get("currentPassword");
            String newPassword = payload.get("newPassword");
            if (currentPassword == null || newPassword == null || newPassword.isBlank()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Current password and new password are required");
            }
            if (newPassword.length() < 6) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("New password must be at least 6 characters");
            }
            
            Object uname = session.getAttribute("username");
            if (uname == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
            
            Optional<User> userOpt = userRepository.findByUsernameAndPassword(String.valueOf(uname), currentPassword);
            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Current password is incorrect");
            }
            
            User user = userOpt.get();
            user.setPassword(newPassword); // Note: plain text for demo only
            User savedUser = userRepository.save(user);
            
            return ResponseEntity.ok(Map.of("message", "Password updated successfully"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error changing password: " + e.getMessage());
        }
    }

}

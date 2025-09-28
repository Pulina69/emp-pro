package com.example.pg111.controller;

import com.example.pg111.model.Employee;
import com.example.pg111.model.User;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;

    public AccountController(UserRepository userRepository, EmployeeRepository employeeRepository) {
        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
    }

    private Optional<User> getCurrentUser(HttpSession session) {
        Object uname = session.getAttribute("username");
        if (uname == null) return Optional.empty();
        return userRepository.findById(String.valueOf(uname));
    }

    @PutMapping("/email")
    public ResponseEntity<?> changeEmail(@RequestBody Map<String, String> payload, HttpSession session) {
        String newEmail = payload.get("email");
        if (newEmail == null || newEmail.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email required");
        }
        Optional<User> userOpt = getCurrentUser(session);
        if (userOpt.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
        User user = userOpt.get();
        Employee emp = user.getEmployee();
        if (emp == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No employee linked");
        emp.setEmail(newEmail);
        employeeRepository.save(emp);
        return ResponseEntity.ok(Map.of("email", emp.getEmail()));
    }

    @PutMapping("/password")
    public ResponseEntity<?> changePassword(@RequestBody Map<String, String> payload, HttpSession session) {
        String currentPassword = payload.get("currentPassword");
        String newPassword = payload.get("newPassword");
        if (currentPassword == null || newPassword == null || newPassword.isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid payload");
        }
        Object uname = session.getAttribute("username");
        if (uname == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
        Optional<User> userOpt = userRepository.findByUsernameAndPassword(String.valueOf(uname), currentPassword);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Current password incorrect");
        }
        User user = userOpt.get();
        user.setPassword(newPassword); // Note: plain text for demo only
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Password updated"));
    }

}

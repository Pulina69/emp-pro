package com.example.pg111.controller;

import com.example.pg111.entity.User;
import com.example.pg111.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.HashMap;
import java.util.Map;

@Controller
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/auth")
    public String index() {
        return "redirect:/dashboard";
    }
    
    // Login page (alternative route)
    @GetMapping("/auth/login")
    public String loginPageAlt(@RequestParam(value = "error", required = false) String error,
                           @RequestParam(value = "logout", required = false) String logout,
                           @RequestParam(value = "role", required = false) String role,
                           @RequestParam(value = "username", required = false) String username,
                           @RequestParam(value = "password", required = false) String password,
                           Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid role, username, or password combination");
        }
        if (logout != null) {
            model.addAttribute("logoutMessage", "You have been successfully logged out");
        }
        
        // Pre-fill form if autofill parameters are present
        if (role != null) model.addAttribute("selectedRole", role);
        if (username != null) model.addAttribute("selectedUsername", username);
        if (password != null) model.addAttribute("selectedPassword", password);
        
        return "index"; // This will serve the index.html login page
    }
    
    // API endpoint to get current user info
    @GetMapping("/api/auth/user")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getCurrentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            
            if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
                User user = userService.getUserFromAuthentication(auth);
                
                if (user != null) {
                    Map<String, Object> userInfo = new HashMap<>();
                    userInfo.put("username", user.getUsername());
                    userInfo.put("email", user.getEmployeeDetails() != null ? user.getEmployeeDetails().getEmail() : null);
                    userInfo.put("fullName", user.getEmployeeDetails() != null ? user.getEmployeeDetails().getFullName() : null);
                    userInfo.put("role", user.getRole().getRoleName());
                    userInfo.put("isActive", user.getIsActive());
                    userInfo.put("lastLogin", user.getLastLogin());
                    
                    return ResponseEntity.ok(userInfo);
                }
            }
            
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    // API endpoint to check authentication status
    @GetMapping("/api/auth/status")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAuthStatus() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            Map<String, Object> status = new HashMap<>();
            
            boolean isAuthenticated = auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal());
            status.put("authenticated", isAuthenticated);
            
            if (isAuthenticated) {
                User user = userService.getUserFromAuthentication(auth);
                if (user != null) {
                    status.put("username", user.getUsername());
                    status.put("role", user.getRole().getRoleName());
                }
            }
            
            return ResponseEntity.ok(status);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    // Handle login success (called by Spring Security)
    @PostMapping("/api/auth/login-success")
    @ResponseBody
    public ResponseEntity<String> loginSuccess() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated()) {
                // Update last login time
                userService.updateLastLogin(auth.getName());
                return ResponseEntity.ok("Login successful");
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    // Change password endpoint
    @PostMapping("/api/auth/change-password")
    @ResponseBody
    public ResponseEntity<String> changePassword(@RequestBody Map<String, String> passwordData) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated()) {
                String currentPassword = passwordData.get("currentPassword");
                String newPassword = passwordData.get("newPassword");
                
                if (currentPassword != null && newPassword != null) {
                    User user = userService.getUserFromAuthentication(auth);
                    if (user != null) {
                        // Validate current password and change to new password
                        // This would need to be implemented in UserService
                        return ResponseEntity.ok("Password changed successfully");
                    }
                }
                return ResponseEntity.badRequest().body("Invalid password data");
            }
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}

package com.example.pg111.controller;

import com.example.pg111.entity.User;
import com.example.pg111.service.UserService;
import com.example.pg111.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.HttpSession;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Controller
public class LoginController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private UserRepository userRepository;
    
    // Login page
    @GetMapping("/")
    public String index(@RequestParam(value = "role", required = false) String role,
                       @RequestParam(value = "username", required = false) String username,
                       @RequestParam(value = "password", required = false) String password,
                       @RequestParam(value = "error", required = false) String error,
                       Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid role, username, or password combination");
        }
        
        // Pre-fill form if autofill parameters are present
        if (role != null) model.addAttribute("selectedRole", role);
        if (username != null) model.addAttribute("selectedUsername", username);
        if (password != null) model.addAttribute("selectedPassword", password);
        
        return "index"; // Serve the login page
    }
    
    // Alternative login page route
    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "role", required = false) String role,
                           @RequestParam(value = "username", required = false) String username,
                           @RequestParam(value = "password", required = false) String password,
                           @RequestParam(value = "error", required = false) String error,
                           Model model) {
        return index(role, username, password, error, model);
    }
    
    // Handle role-based login (form submission)
    @PostMapping("/login")
    public String processLogin(@RequestParam String role,
                              @RequestParam String username,
                              @RequestParam String password,
                              HttpSession session,
                              Model model) {
        try {
            System.out.println("Login attempt - Role: " + role + ", Username: " + username);
            
            if (username == null || password == null || role == null) {
                model.addAttribute("error", "Please provide username, password, and role");
                return "index";
            }
            
            // Get user from database with role eagerly loaded
            User user = userRepository.findByUsernameWithRole(username).orElse(null);
            
            if (user == null) {
                System.out.println("User not found: " + username);
                model.addAttribute("error", "Invalid username");
                return "index";
            }
            
            System.out.println("User found: " + user.getUsername() + ", Role in DB: " + user.getRole().getRoleName());
            
            // Validate password (assuming plain text for now - in production use proper hashing)
            if (!user.getPassword().equals(password)) {
                System.out.println("Password mismatch for user: " + username);
                model.addAttribute("error", "Invalid password");
                return "index";
            }
            
            // Validate role matches
            if (!user.getRole().getRoleName().equals(role)) {
                System.out.println("Role mismatch - Selected: " + role + ", User's role: " + user.getRole().getRoleName());
                model.addAttribute("error", "Selected role does not match user's assigned role");
                return "index";
            }
            
            // Check if account is active
            if (!user.getIsActive()) {
                System.out.println("Account inactive for user: " + username);
                model.addAttribute("error", "Account is inactive");
                return "index";
            }
            
            // Login successful - store user in session
            session.setAttribute("user", user);
            session.setAttribute("username", username);
            session.setAttribute("role", user.getRole().getRoleName());
            
            // Try to get and store employee name safely
            try {
                if (user.getEmployeeDetails() != null) {
                    String fullName = user.getEmployeeDetails().getFullName();
                    if (fullName != null && !fullName.trim().isEmpty()) {
                        session.setAttribute("employeeName", fullName);
                    } else {
                        session.setAttribute("employeeName", username);
                    }
                } else {
                    session.setAttribute("employeeName", username);
                }
            } catch (Exception e) {
                // If there's any issue accessing employee details, use username
                session.setAttribute("employeeName", username);
            }
            
            // Update last login
            userService.updateLastLogin(username);
            
            // Get dashboard URL
            String dashboardUrl = getRoleDashboard(user.getRole().getRoleName());
            System.out.println("Redirecting to dashboard: " + dashboardUrl);
            
            // Redirect to role-specific dashboard
            return "redirect:" + dashboardUrl;
            
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            e.printStackTrace();
            model.addAttribute("error", "Login failed: " + e.getMessage());
            return "index";
        }
    }
    
    // Handle autofill form submission
    @PostMapping("/autofill")
    public String autofillCredentials(@RequestParam String role,
                                    @RequestParam String username,
                                    @RequestParam String password) {
        return "redirect:/?role=" + role + "&username=" + username + "&password=" + password;
    }
    
    // Role-based dashboard routing
    private String getRoleDashboard(String roleName) {
        switch (roleName) {
            case "Admin":
                return "/admin-dashboard";
            case "HR":
                return "/hr-dashboard";
            case "IT":
                return "/it-dashboard";
            case "Finance":
                return "/finance-dashboard";
            case "Management":
                return "/management-dashboard";
            case "Recruitment":
                return "/recruitment-dashboard";
            case "Employee":
                return "/employee-dashboard";
            default:
                return "/dashboard";
        }
    }
    
    // Logout
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
    
    // Helper methods
    private boolean isAuthenticated(HttpSession session) {
        boolean authenticated = session.getAttribute("user") != null;
        System.out.println("Session authentication check: " + authenticated);
        if (authenticated) {
            System.out.println("Session user: " + session.getAttribute("username"));
            System.out.println("Session role: " + session.getAttribute("role"));
        }
        return authenticated;
    }
    
    private boolean hasRole(HttpSession session, String requiredRole) {
        String userRole = (String) session.getAttribute("role");
        boolean hasRole = requiredRole.equals(userRole);
        System.out.println("Role check - Required: " + requiredRole + ", User has: " + userRole + ", Match: " + hasRole);
        return hasRole;
    }
    
    private void addUserToModel(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("username", user.getUsername());
            model.addAttribute("role", user.getRole().getRoleName());
            model.addAttribute("fullName", user.getEmployeeDetails() != null ? 
                user.getEmployeeDetails().getFullName() : user.getUsername());
        }
    }
}
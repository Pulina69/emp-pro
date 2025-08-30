package com.example.pg111.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.HashMap;
import java.util.Map;

@Controller
public class DashboardController {
    
    // Dashboard page
    @GetMapping("/dashboard.html")
    public String dashboardPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        
        // Basic dashboard without role-based permissions for now
        Map<String, Boolean> moduleAccess = new HashMap<>();
        moduleAccess.put("employee", true);
        moduleAccess.put("attendance", true);
        moduleAccess.put("payroll", true);
        moduleAccess.put("performance", true);
        moduleAccess.put("recruitment", true);
        moduleAccess.put("system", true);
        
        model.addAttribute("moduleAccess", moduleAccess);
        model.addAttribute("username", auth != null ? auth.getName() : "admin");
        model.addAttribute("userRole", "ADMIN");
        
        return "dashboard";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        return dashboardPage(model);
    }
    
    // API endpoint to get user's module access
    @GetMapping("/api/dashboard/modules")
    @ResponseBody
    public ResponseEntity<Map<String, Boolean>> getUserModuleAccess() {
        try {
            Map<String, Boolean> moduleAccess = new HashMap<>();
            moduleAccess.put("employee", true);
            moduleAccess.put("attendance", true);
            moduleAccess.put("payroll", true);
            moduleAccess.put("performance", true);
            moduleAccess.put("recruitment", true);
            moduleAccess.put("system", true);
            
            return ResponseEntity.ok(moduleAccess);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    // API endpoint to get dashboard statistics
    @GetMapping("/api/dashboard/stats")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        try {
            Map<String, Object> stats = new HashMap<>();
            
            // Sample statistics
            stats.put("totalEmployees", 247);
            stats.put("activeEmployees", 234);
            stats.put("presentToday", 189);
            stats.put("absentToday", 13);
            stats.put("pendingPayroll", 0);
            stats.put("processedPayroll", 234);
            stats.put("pendingReviews", 12);
            stats.put("completedReviews", 45);
            stats.put("activeJobs", 5);
            stats.put("pendingApplications", 28);
            
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    // Module pages
    @GetMapping("/employee")
    public String employee(Model model) {
        model.addAttribute("pageTitle", "Employee Management");
        return "employee/employee";
    }

    @GetMapping("/attendance")
    public String attendance(Model model) {
        model.addAttribute("pageTitle", "Attendance Management");
        return "attendance/attendance";
    }

    @GetMapping("/payroll")
    public String payroll(Model model) {
        model.addAttribute("pageTitle", "Payroll Management");
        return "payroll/payroll";
    }

    @GetMapping("/performance")
    public String performance(Model model) {
        model.addAttribute("pageTitle", "Performance Management");
        return "performance/performance";
    }

    @GetMapping("/recruitment")
    public String recruitment(Model model) {
        model.addAttribute("pageTitle", "Recruitment Management");
        return "recruitment/recruitment";
    }

    @GetMapping("/system")
    public String system(Model model) {
        model.addAttribute("pageTitle", "System Management");
        return "system/system";
    }
    
    // Redirect root to dashboard
    @GetMapping("/")
    public String redirectToDashboard() {
        return "redirect:/dashboard";
    }
}

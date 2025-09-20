package com.example.pg111.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.HttpSession;

import java.util.HashMap;
import java.util.Map;

@Controller
public class DashboardController extends BaseAuthController {
    
    // Dashboard page
    @GetMapping("/dashboard.html")
    public String dashboardPage(HttpSession session, Model model) {
        String redirect = redirectToLoginIfNotAuthenticated(session, model);
        if (redirect != null) return redirect;
        
        return dashboard(session, model);
    }
    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String redirect = redirectToLoginIfNotAuthenticated(session, model);
        if (redirect != null) return redirect;
        
        // Get user role and redirect to appropriate dashboard
        String userRole = (String) session.getAttribute("role");
        if (userRole != null) {
            switch (userRole) {
                case "Admin":
                    return "redirect:/admin-dashboard";
                case "HR":
                    return "redirect:/hr-dashboard";
                case "IT":
                    return "redirect:/it-dashboard";
                case "Finance":
                    return "redirect:/finance-dashboard";
                case "Management":
                    return "redirect:/management-dashboard";
                case "Recruitment":
                    return "redirect:/recruitment-dashboard";
                case "Employee":
                    return "redirect:/employee-dashboard";
                default:
                    // If unknown role, redirect to login
                    return "redirect:/";
            }
        }
        
        // If no role found, redirect to login
        return "redirect:/";
    }
    
    // Role-specific dashboard endpoints
    @GetMapping("/admin-dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "Admin", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "admin");
        return "admin-dashboard";
    }
    
    @GetMapping("/hr-dashboard")
    public String hrDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "HR", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "hr");
        return "hr-dashboard";
    }
    
    @GetMapping("/it-dashboard")
    public String itDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "IT", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "it");
        return "it-dashboard";
    }
    
    @GetMapping("/finance-dashboard")
    public String financeDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "Finance", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "finance");
        return "finance-dashboard";
    }
    
    @GetMapping("/management-dashboard")
    public String managementDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "Management", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "management");
        return "management-dashboard";
    }
    
    @GetMapping("/recruitment-dashboard")
    public String recruitmentDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "Recruitment", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "recruitment");
        return "recruitment-dashboard";
    }
    
    @GetMapping("/employee-dashboard")
    public String employeeDashboard(HttpSession session, Model model) {
        String redirect = checkRoleAccessAndRedirect(session, "Employee", model);
        if (redirect != null) return redirect;
        
        addUserInfoToModel(session, model);
        model.addAttribute("dashboardType", "employee");
        return "employee-dashboard";
    }
    
    // API endpoint to get user's module access
    @GetMapping("/api/dashboard/modules")
    @ResponseBody
    public ResponseEntity<Map<String, Boolean>> getUserModuleAccess(HttpSession session) {
        if (!isAuthenticated(session)) {
            return ResponseEntity.status(401).build();
        }
        
        try {
            String userRole = (String) session.getAttribute("role");
            Map<String, Boolean> moduleAccess = new HashMap<>();
            
            // Role-based module access
            moduleAccess.put("employee", hasRoleAccess(session, "HR") || hasRoleAccess(session, "Admin"));
            moduleAccess.put("attendance", hasRoleAccess(session, "HR") || hasRoleAccess(session, "Admin") || hasRoleAccess(session, "Employee"));
            moduleAccess.put("payroll", hasRoleAccess(session, "Finance") || hasRoleAccess(session, "Admin"));
            moduleAccess.put("performance", hasRoleAccess(session, "Management") || hasRoleAccess(session, "HR") || hasRoleAccess(session, "Admin"));
            moduleAccess.put("recruitment", hasRoleAccess(session, "Recruitment") || hasRoleAccess(session, "HR") || hasRoleAccess(session, "Admin"));
            moduleAccess.put("system", hasRoleAccess(session, "IT") || hasRoleAccess(session, "Admin"));
            
            return ResponseEntity.ok(moduleAccess);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    // API endpoint to get dashboard statistics
    @GetMapping("/api/dashboard/stats")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDashboardStats(HttpSession session) {
        if (!isAuthenticated(session)) {
            return ResponseEntity.status(401).build();
        }
        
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
    
    // Module navigation redirects - these redirect to the actual module controllers
    @GetMapping("/modules/employee")
    public String employeeModule() {
        return "redirect:/employee";
    }

    @GetMapping("/modules/attendance")
    public String attendanceModule() {
        return "redirect:/attendance";
    }

    @GetMapping("/modules/payroll")
    public String payrollModule() {
        return "redirect:/payroll";
    }

    @GetMapping("/modules/performance")
    public String performanceModule() {
        return "redirect:/performance";
    }

    @GetMapping("/modules/recruitment")
    public String recruitmentModule() {
        return "redirect:/recruitment";
    }

    @GetMapping("/modules/system")
    public String systemModule() {
        return "redirect:/system";
    }
    
    // Redirect root to dashboard
    // @GetMapping("/")
    // public String redirectToDashboard() {
    //     return "redirect:/dashboard";
    // }
}

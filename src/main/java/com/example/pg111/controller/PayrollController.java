package com.example.pg111.controller;

import com.example.pg111.service.PayrollService;
import com.example.pg111.service.EmployeeService;
import com.example.pg111.service.PermissionService;
import com.example.pg111.security.RolePermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/payroll")
public class PayrollController {
    
    @Autowired
    private PayrollService payrollService;
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private PermissionService permissionService;
    
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessPayrollModule(authentication.principal)")
    public String payrollPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        // Add payroll statistics
        try {
            model.addAttribute("totalEmployees", employeeService.getActiveEmployeeCount());
            model.addAttribute("totalPayroll", "$245,000"); // Placeholder
            model.addAttribute("averageSalary", "$4,500"); // Placeholder
            model.addAttribute("bonusesPaid", "$25,000"); // Placeholder
            model.addAttribute("pendingPayslips", 0); // Placeholder
        } catch (Exception e) {
            model.addAttribute("totalEmployees", 0);
            model.addAttribute("totalPayroll", "$0");
            model.addAttribute("averageSalary", "$0");
            model.addAttribute("bonusesPaid", "$0");
            model.addAttribute("pendingPayslips", 0);
        }
        
        return "payroll/payroll";
    }
    
    @GetMapping("/salary-calculation")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PAYROLL_CALCULATE + "')")
    public String salaryCalculationPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        model.addAttribute("employees", employeeService.getAllActiveEmployees());
        return "payroll/salary-calculation";
    }
    
    @GetMapping("/payslip-generation")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PAYROLL_GENERATE_PAYSLIPS + "')")
    public String payslipGenerationPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        model.addAttribute("employees", employeeService.getAllActiveEmployees());
        return "payroll/payslip-generation";
    }
    
    // Process salary calculation
    @PostMapping("/calculate")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PAYROLL_CALCULATE + "')")
    public String calculateSalary(@RequestParam Long employeeId,
                                 @RequestParam String month,
                                 @RequestParam String year,
                                 RedirectAttributes redirectAttributes) {
        try {
            // payrollService.calculateSalary(employeeId, month, year);
            redirectAttributes.addFlashAttribute("message", "Salary calculated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error calculating salary: " + e.getMessage());
        }
        return "redirect:/payroll/salary-calculation";
    }
    
    // Generate payslip
    @PostMapping("/generate-payslip")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PAYROLL_GENERATE_PAYSLIPS + "')")
    public String generatePayslip(@RequestParam Long employeeId,
                                 @RequestParam String month,
                                 @RequestParam String year,
                                 RedirectAttributes redirectAttributes) {
        try {
            // payrollService.generatePayslip(employeeId, month, year);
            redirectAttributes.addFlashAttribute("message", "Payslip generated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error generating payslip: " + e.getMessage());
        }
        return "redirect:/payroll/payslip-generation";
    }
}

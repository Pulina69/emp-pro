package com.example.pg111.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/payroll")
public class PayrollController {
    
    @GetMapping("")
    public String payrollPage(Model model) {
        // Add payroll data to model
        model.addAttribute("totalPayroll", "$245,000");
        model.addAttribute("averageSalary", "$4,500");
        model.addAttribute("bonusesPaid", "$25,000");
        return "payroll/payroll";
    }
    
    @GetMapping("/salary-calculation")
    public String salaryCalculationPage() {
        return "payroll/salary-calculation";
    }
    
    @GetMapping("/payslip-generation")
    public String payslipGenerationPage() {
        return "payroll/payslip-generation";
    }
}

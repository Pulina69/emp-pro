package com.example.emppro.controller;

import com.example.emppro.model.Payroll;
import com.example.emppro.service.PayrollService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@CrossOrigin(origins = "*")
public class PayrollController {
    
    private final PayrollService payrollService;
    
    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }
    
    @GetMapping
    public List<Payroll> getAllPayrolls() {
        return payrollService.getAllPayrolls();
    }
    
    @GetMapping("/employee/{employeeId}")
    public List<Payroll> getPayrollsByEmployeeId(@PathVariable String employeeId) {
        return payrollService.getPayrollsByEmployeeId(employeeId);
    }
    
    @GetMapping("/month/{month}/year/{year}")
    public List<Payroll> getPayrollsByMonthAndYear(@PathVariable int month, @PathVariable int year) {
        return payrollService.getPayrollsByMonthAndYear(month, year);
    }
    
    @PostMapping("/generate/{employeeId}/{month}/{year}")
    public Payroll generatePayroll(@PathVariable String employeeId, 
                                 @PathVariable int month, 
                                 @PathVariable int year) {
        return payrollService.generatePayroll(employeeId, month, year);
    }
}

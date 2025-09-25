package com.example.pg111.controller;

import com.example.pg111.model.Payroll;
import com.example.pg111.service.PayrollService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/payrolls")
public class PayrollController {
	private final PayrollService payrollService;

	public PayrollController(PayrollService payrollService) { this.payrollService = payrollService; }

	@GetMapping
	public List<Payroll> getAllPayrolls() { return payrollService.getAllPayrolls(); }

	@PostMapping
	public Payroll addPayroll(@RequestBody Payroll payroll) { return payrollService.addPayroll(payroll); }
}

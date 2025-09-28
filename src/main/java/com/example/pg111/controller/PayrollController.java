package com.example.pg111.controller;

import com.example.pg111.model.Payroll;
import com.example.pg111.service.PayrollService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

@RestController
@RequestMapping("/api/payrolls")
public class PayrollController {
	private final PayrollService payrollService;

	public PayrollController(PayrollService payrollService) { this.payrollService = payrollService; }

	@GetMapping
	public List<Payroll> getAllPayrolls() { return payrollService.getAllPayrolls(); }

	@PostMapping
	public Payroll addPayroll(@RequestBody Payroll payroll) { return payrollService.addPayroll(payroll); }

	// GET /api/payrolls/month?ym=2025-08
	@GetMapping("/month")
	public List<Payroll> getByMonth(@RequestParam("ym") String ym) {
		try {
			YearMonth yearMonth = YearMonth.parse(ym);
			return payrollService.findByMonth(yearMonth);
		} catch (DateTimeParseException ex) {
			// fallback to all
			return payrollService.getAllPayrolls();
		}
	}

	// POST /api/payrolls/process-month?ym=2025-08 -> marks as Paid
	@PostMapping("/process-month")
	public int processMonth(@RequestParam("ym") String ym) {
		YearMonth yearMonth = YearMonth.parse(ym);
		return payrollService.processMonth(yearMonth);
	}
}

package com.example.pg111.controller;

import com.example.pg111.model.Payroll;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.example.pg111.service.PayrollService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

@RestController
@RequestMapping("/api/payrolls")
public class PayrollController {
	@PutMapping("/{id}/status")
	public Payroll updatePayrollStatus(@PathVariable("id") Integer id, @RequestBody StatusUpdateRequest req) {
		Payroll payroll = payrollService.getPayrollById(id);
		if (payroll == null) throw new RuntimeException("Payroll not found");
		payroll.setStatus(req.getStatus());
		return payrollService.savePayroll(payroll);
	}

	public static class StatusUpdateRequest {
		private String status;
		public String getStatus() { return status; }
		public void setStatus(String status) { this.status = status; }
	}
	private final PayrollService payrollService;
	private final EmployeeRepository employeeRepository;
	private final UserRepository userRepository;

	public PayrollController(PayrollService payrollService, EmployeeRepository employeeRepository, UserRepository userRepository) {
		this.payrollService = payrollService;
		this.employeeRepository = employeeRepository;
		this.userRepository = userRepository;
	}

	@GetMapping
	public List<Payroll> getAllPayrolls() { return payrollService.getAllPayrolls(); }

	@GetMapping("/me")
	public List<Payroll> myPayrolls(HttpSession session, HttpServletRequest request) {
		String employeeId = resolveEmployeeId(session, request);
		if (employeeId == null) return List.of();
		return payrollService.findByEmployeeId(employeeId);
	}

	@PostMapping
	public Payroll addPayroll(@RequestBody Payroll payroll) { return payrollService.addPayroll(payroll); }

	@DeleteMapping("/{id}")
	public void deletePayroll(@PathVariable("id") Integer id) {
		payrollService.deletePayroll(id);
	}

	@PutMapping("/{id}")
	public Payroll updatePayroll(@PathVariable("id") Integer id, @RequestBody Payroll payload) {
		// Allow updating employee by id if provided in payload.employee.id
		return payrollService.updatePayroll(id, payload, payload.getEmployee());
	}

	@GetMapping("/month")
	public List<Payroll> getByMonth(@RequestParam("ym") String ym) {
		try {
			YearMonth yearMonth = YearMonth.parse(ym);
			return payrollService.findByMonth(yearMonth);
		} catch (DateTimeParseException ex) {
			return payrollService.getAllPayrolls();
		}
	}

	@PostMapping("/process-month")
	public int processMonth(@RequestParam("ym") String ym) {
		YearMonth yearMonth = YearMonth.parse(ym);
		return payrollService.processMonth(yearMonth);
	}

	private String resolveEmployeeId(HttpSession session, HttpServletRequest request) {
		Object sid = session.getAttribute("employeeId");
		if (sid != null) return String.valueOf(sid);
		Object uname = session.getAttribute("username");
		if (uname != null) {
			var u = userRepository.findById(String.valueOf(uname));
			if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
		}
		if (request.getCookies()!=null) {
			for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
			for (var c: request.getCookies()) if ("username".equals(c.getName())) {
				String cookieUsername = c.getValue();
				var u = userRepository.findById(cookieUsername);
				if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
			}
		}
		return null;
	}
}

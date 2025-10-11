package com.example.pg111.service;

import com.example.pg111.model.Payroll;
import com.example.pg111.repository.PayrollRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.YearMonth;
import java.time.LocalDate;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.EmployeeRepository;

@Service
public class PayrollService {
	private final PayrollRepository payrollRepository;
	private final EmployeeRepository employeeRepository;

	public PayrollService(PayrollRepository payrollRepository, EmployeeRepository employeeRepository) {
		this.payrollRepository = payrollRepository;
		this.employeeRepository = employeeRepository;
	}

	public List<Payroll> getAllPayrolls() {
		return payrollRepository.findAll();
	}

	public Payroll addPayroll(Payroll payroll) {
		// Calculate net salary: basic + allowances - deductions
		double basic = payroll.getBasicSalary() != null ? payroll.getBasicSalary() : 0.0;
		double allowances = parseAmount(payroll.getAllowances());
		double deductions = parseAmount(payroll.getDeductions());
		double net = basic + allowances - deductions;
		payroll.setNetSalary(net);
		return payrollRepository.save(payroll);
	}

	public List<Payroll> findByMonth(YearMonth ym) {
		LocalDate start = ym.atDay(1);
		LocalDate end = ym.atEndOfMonth();
		return payrollRepository.findByPeriodEndBetween(start, end);
	}

	public List<Payroll> findByEmployeeId(String employeeId) {
		Employee emp = employeeRepository.findById(employeeId).orElse(null);
		if (emp == null) return List.of();
		return payrollRepository.findByEmployee(emp);
	}

	public int processMonth(YearMonth ym) {
		List<Payroll> monthPayrolls = findByMonth(ym);
		monthPayrolls.forEach(p -> p.setStatus("Paid"));
		payrollRepository.saveAll(monthPayrolls);
		return monthPayrolls.size();
	}

	// Helper: parse JSON string like {"bonus":500,"other":100} or simple number
	private double parseAmount(String value) {
		if (value == null || value.isEmpty()) return 0.0;
		value = value.trim();
		if (value.startsWith("{")) {
			double sum = 0.0;
			value = value.replaceAll("[{}\"]", "");
			String[] parts = value.split(",");
			for (String part : parts) {
				String[] kv = part.split(":");
				if (kv.length == 2) {
					try { sum += Double.parseDouble(kv[1].trim()); } catch (Exception ignored) {} 
				}
			}
			return sum;
		} else {
			try { return Double.parseDouble(value); } catch (Exception ignored) { return 0.0; }
		}
	}
}

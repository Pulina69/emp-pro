package com.example.pg111.controller;

import com.example.pg111.dto.FinanceMetricsDto;
import com.example.pg111.model.Payroll;
import com.example.pg111.repository.PayrollRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/finance")
public class FinanceController {
    private final PayrollRepository payrollRepository;

    public FinanceController(PayrollRepository payrollRepository) {
        this.payrollRepository = payrollRepository;
    }

    @GetMapping("/metrics")
    public FinanceMetricsDto getMetrics() {
        // Get current month data
        YearMonth ym = YearMonth.now();
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();
        List<Payroll> monthPayrolls = payrollRepository.findByPeriodEndBetween(start, end);
        
        // If no current month data, get all available payroll data for demo purposes
        if (monthPayrolls.isEmpty()) {
            monthPayrolls = payrollRepository.findAll();
        }

        double total = monthPayrolls.stream()
                .mapToDouble(p -> p.getNetSalary() != null ? p.getNetSalary() : 0.0)
                .sum();
        long generated = monthPayrolls.size();
        long pending = monthPayrolls.stream()
                .filter(p -> p.getStatus() != null && p.getStatus().equalsIgnoreCase("Pending"))
                .count();

        return new FinanceMetricsDto(total, generated, pending);
    }
}

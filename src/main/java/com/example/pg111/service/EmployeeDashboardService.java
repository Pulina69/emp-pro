package com.example.pg111.service;

import com.example.pg111.dto.EmployeeDashboardDto;
import com.example.pg111.model.Employee;
import com.example.pg111.model.LeaveBalance;
import com.example.pg111.model.LeaveRequest;
import com.example.pg111.model.Payroll;
import com.example.pg111.model.PerformanceReview;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.LeaveBalanceRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import com.example.pg111.repository.PayrollRepository;
import com.example.pg111.repository.PerformanceReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeDashboardService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private LeaveBalanceRepository leaveBalanceRepository;
    @Autowired
    private LeaveRequestRepository leaveRequestRepository;
    @Autowired
    private PayrollRepository payrollRepository;
    @Autowired
    private PerformanceReviewRepository performanceReviewRepository;

    public EmployeeDashboardDto getDashboardData(String employeeId) {
        EmployeeDashboardDto dto = new EmployeeDashboardDto();
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if (employee == null) return dto;

        // Leave balances (null-safe)
        List<LeaveBalance> balances = leaveBalanceRepository.findAll();
        int annualAllocated = balances.stream()
            .filter(b -> b != null && b.getEmployee() != null && b.getEmployee().getId() != null && b.getLeaveType() != null && b.getLeaveType().getName() != null)
            .filter(b -> employeeId.equals(b.getEmployee().getId()) && b.getLeaveType().getName().equalsIgnoreCase("Annual"))
            .mapToInt(b -> safeInt(b.getTotalDays()))
            .sum();
        int annualUsed = balances.stream()
            .filter(b -> b != null && b.getEmployee() != null && b.getEmployee().getId() != null && b.getLeaveType() != null && b.getLeaveType().getName() != null)
            .filter(b -> employeeId.equals(b.getEmployee().getId()) && b.getLeaveType().getName().equalsIgnoreCase("Annual"))
            .mapToInt(b -> safeInt(b.getUsedDays()))
            .sum();
        dto.setAnnualLeaveBalance(annualAllocated); // first card: allocated days
        dto.setSickLeaveTaken(annualUsed);          // second card: used days

        // Upcoming leave
        List<LeaveRequest> requests = leaveRequestRepository.findByEmployee(employee);
        LeaveRequest upcoming = requests.stream()
            .filter(r -> r != null && r.getStatus() != null && r.getStartDate() != null && r.getEndDate() != null)
            .filter(r -> r.getStatus().equalsIgnoreCase("Approved") && r.getStartDate().isAfter(java.time.LocalDate.now()))
            .findFirst().orElse(null);
        if (upcoming != null) {
            dto.setUpcomingLeave(upcoming.getLeaveType().getName() + ": " + upcoming.getStartDate() + " - " + upcoming.getEndDate());
        }

        // Last net salary
        List<Payroll> payrolls = payrollRepository.findByEmployee(employee);
        Payroll lastPayroll = payrolls.stream()
            .filter(p -> p != null && p.getStatus() != null && p.getPeriodEnd() != null)
            .filter(p -> p.getStatus().equalsIgnoreCase("Paid"))
            .max((a, b) -> a.getPeriodEnd().compareTo(b.getPeriodEnd())).orElse(null);
        if (lastPayroll != null) {
            dto.setLastNetSalary(lastPayroll.getNetSalary());
        }

        // Last review rating
        List<PerformanceReview> reviews = performanceReviewRepository.findByEmployee(employee);
        PerformanceReview lastReview = reviews.stream()
            .filter(r -> r != null && r.getReviewDate() != null)
            .max((a, b) -> a.getReviewDate().compareTo(b.getReviewDate())).orElse(null);
        if (lastReview != null) {
            dto.setLastReviewRating(lastReview.getRating());
        }

        // Reminders (example: upcoming review goals)
        if (lastReview != null && lastReview.getGoals() != null && !lastReview.getGoals().isEmpty()) {
            dto.setReminders("Upcoming goals: " + lastReview.getGoals());
        } else {
            dto.setReminders("");
        }

        return dto;
    }

    private int safeInt(Integer v) { return v == null ? 0 : v; }
}

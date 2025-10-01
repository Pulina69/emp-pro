package com.example.pg111.controller;

import com.example.pg111.repository.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class StatsController {
    private final EmployeeRepository employeeRepository;
    private final ApplicationRepository applicationRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final JobRepository jobRepository;
    private final PayrollRepository payrollRepository;

    public StatsController(EmployeeRepository employeeRepository,
                          ApplicationRepository applicationRepository,
                          LeaveRequestRepository leaveRequestRepository,
                          JobRepository jobRepository,
                          PayrollRepository payrollRepository) {
        this.employeeRepository = employeeRepository;
        this.applicationRepository = applicationRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.jobRepository = jobRepository;
        this.payrollRepository = payrollRepository;
    }

    // Basic system totals for dashboards
    @GetMapping("/api/analytics/system-totals")
    public Map<String, Long> systemTotals() {
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("Employees", employeeRepository.count());
        result.put("Jobs", jobRepository.count());
        result.put("Payrolls", payrollRepository.count());
        result.put("Applications", applicationRepository.count());
        result.put("Leave Requests", leaveRequestRepository.count());
        return result;
    }

    // Basic employee distribution by department
    @GetMapping("/api/analytics/employee-distribution")
    public Map<String, Long> employeeDistribution() {
        Map<String, Long> result = new LinkedHashMap<>();
        try {
            List<Object[]> rows = employeeRepository.countByDepartment();
            for (Object[] r : rows) {
                if (r == null || r.length < 2) continue;
                String dept = String.valueOf(r[0]);
                Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
                result.put(dept, n.longValue());
            }
        } catch (Exception e) {
            // Fallback
            result.put("General", 1L);
        }
        return result;
    }

    // Basic recruitment pipeline
    @GetMapping("/api/analytics/recruitment-pipeline")
    public Map<String, Long> recruitmentPipeline() {
        Map<String, Long> result = new LinkedHashMap<>();
        try {
            List<Object[]> rows = applicationRepository.countByStatus();
            for (Object[] r : rows) {
                if (r == null || r.length < 2) continue;
                String status = String.valueOf(r[0]);
                Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
                result.put(status, n.longValue());
            }
        } catch (Exception e) {
            // Fallback
            result.put("Applied", 0L);
        }
        return result;
    }

    // Basic performance ratings
    @GetMapping("/api/analytics/performance-ratings")
    public Map<String, Long> performanceRatings() {
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("Excellent", 0L);
        result.put("Good", 0L);
        result.put("Average", 0L);
        result.put("Needs Improvement", 0L);
        return result;
    }

    // Basic leave overview
    @GetMapping("/api/analytics/leave-overview")
    public Map<String, Long> leaveOverview() {
        Map<String, Long> result = new LinkedHashMap<>();
        try {
            List<Object[]> rows = leaveRequestRepository.countByStatus();
            for (Object[] r : rows) {
                if (r == null || r.length < 2) continue;
                String status = String.valueOf(r[0]);
                Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
                result.put(status, n.longValue());
            }
        } catch (Exception e) {
            // Fallback
            result.put("Pending", 0L);
        }
        return result;
    }

    // Basic pending approvals
    @GetMapping("/api/analytics/pending-approvals")
    public Map<String, Long> pendingApprovals() {
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("Leave Pending", 0L);
        result.put("Applications Interviewing", 0L);
        result.put("Reviews Due Soon", 0L);
        return result;
    }
}
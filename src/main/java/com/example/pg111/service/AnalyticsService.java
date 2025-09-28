package com.example.pg111.service;

import com.example.pg111.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AnalyticsService {
    private final EmployeeRepository employeeRepository;
    private final ApplicationRepository applicationRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final JobRepository jobRepository;
    private final PayrollRepository payrollRepository;

    public AnalyticsService(EmployeeRepository employeeRepository,
                            ApplicationRepository applicationRepository,
                            LeaveRequestRepository leaveRequestRepository,
                            PerformanceReviewRepository performanceReviewRepository,
                            JobRepository jobRepository,
                            PayrollRepository payrollRepository) {
        this.employeeRepository = employeeRepository;
        this.applicationRepository = applicationRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.jobRepository = jobRepository;
        this.payrollRepository = payrollRepository;
    }

    // Pie chart: Employee distribution by department
    public Map<String, Long> getEmployeeDistribution() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> rows = employeeRepository.countByDepartment();
        for (Object[] r : rows) {
            if (r == null || r.length < 2) continue;
            String dept = String.valueOf(r[0]);
            Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
            result.put(dept, n.longValue());
        }
        return result;
    }

    // Bar chart: Recruitment pipeline status
    public Map<String, Long> getRecruitmentPipeline() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> rows = applicationRepository.countByStatus();
        for (Object[] r : rows) {
            if (r == null || r.length < 2) continue;
            String status = String.valueOf(r[0]);
            Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
            result.put(status, n.longValue());
        }
        return result;
    }

    // Histogram: Performance ratings buckets
    public Map<String, Long> getPerformanceRatings() {
        long excellent = 0, good = 0, average = 0, needs = 0;
        List<Double> ratings = performanceReviewRepository.findAllRatings();
        if (ratings != null) {
            for (Double d : ratings) {
                if (d == null) continue;
                if (d >= 4.5) excellent++;
                else if (d >= 3.5) good++;
                else if (d >= 2.5) average++;
                else needs++;
            }
        }
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("Excellent", excellent);
        result.put("Good", good);
        result.put("Average", average);
        result.put("Needs Improvement", needs);
        return result;
    }

    // System totals: employees, jobs, leave, payrolls, applications
    public Map<String, Long> getSystemTotals() {
        Map<String, Long> result = new LinkedHashMap<>();
        result.put("Employees", employeeRepository.count());
        result.put("Jobs", jobRepository.count());
        result.put("Payrolls", payrollRepository.count());
        result.put("Applications", applicationRepository.count());
        result.put("Leave Requests", leaveRequestRepository.count());
        return result;
    }
}

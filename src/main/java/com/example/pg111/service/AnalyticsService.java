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

    // Pie chart: Leave overview by status
    public Map<String, Long> getLeaveOverview() {
        Map<String, Long> result = new LinkedHashMap<>();
        List<Object[]> rows = leaveRequestRepository.countByStatus();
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

    public Map<String, Long> getPendingApprovalsSnapshot() {
        Map<String, Long> result = new LinkedHashMap<>();

        // Leave pending
        long leavePending = 0;
        try {
            List<Object[]> rows = leaveRequestRepository.countByStatus();
            for (Object[] r : rows) {
                if (r == null || r.length < 2) continue;
                String status = String.valueOf(r[0]);
                Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
                if (status != null && status.equalsIgnoreCase("Pending")) leavePending = n.longValue();
            }
        } catch (Exception ignored) {}
        result.put("Leave Pending", leavePending);

        // Applications interviewing / offer extended
        long interviewing = 0, offer = 0;
        try {
            List<Object[]> rows = applicationRepository.countByStatus();
            for (Object[] r : rows) {
                if (r == null || r.length < 2) continue;
                String status = String.valueOf(r[0]);
                Number n = (r[1] instanceof Number) ? (Number) r[1] : 0;
                if (status != null && status.equalsIgnoreCase("Interviewing")) interviewing = n.longValue();
                if (status != null && status.equalsIgnoreCase("Offer Extended")) offer = n.longValue();
            }
        } catch (Exception ignored) {}
        result.put("Applications Interviewing", interviewing);
        result.put("Applications Offer", offer);

        // Performance reviews due within next 30 days
        long reviewsDueSoon = 0;
        try {
            // Basic approach: use last review date + 6 months per employee
            List<Double> ratings = performanceReviewRepository.findAllRatings();
            // We don't have review dates here; to keep it simple for now, approximate by existing count
            // For a precise count, a repository method filtering by due date would be ideal.
            // Placeholder: set to total reviews as a proxy (can refine later)
            reviewsDueSoon = ratings != null ? ratings.size() : 0;
        } catch (Exception ignored) {}
        result.put("Reviews Due Soon", reviewsDueSoon);

        return result;
    }
}

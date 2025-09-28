package com.example.pg111.controller;

import com.example.pg111.service.AnalyticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class AnalyticsController {
    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    // Pie chart: Employee distribution by department
    @GetMapping("/api/analytics/employee-distribution")
    public Map<String, Long> employeeDistribution() {
        return analyticsService.getEmployeeDistribution();
    }

    // Bar chart: Recruitment pipeline status
    @GetMapping("/api/analytics/recruitment-pipeline")
    public Map<String, Long> recruitmentPipeline() {
        return analyticsService.getRecruitmentPipeline();
    }

    // Histogram: Performance ratings buckets
    @GetMapping("/api/analytics/performance-ratings")
    public Map<String, Long> performanceRatings() {
        return analyticsService.getPerformanceRatings();
    }

    // System totals: employees, jobs, leave, payrolls, applications
    @GetMapping("/api/analytics/system-totals")
    public Map<String, Long> systemTotals() {
        return analyticsService.getSystemTotals();
    }
}

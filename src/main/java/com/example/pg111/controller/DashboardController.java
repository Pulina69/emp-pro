package com.example.pg111.controller;

import com.example.pg111.repository.*;
import com.example.pg111.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class DashboardController {
    private final EmployeeRepository employeeRepository;
    private final JobRepository jobRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayrollRepository payrollRepository;
    private final ApplicationRepository applicationRepository;
    private final DashboardService dashboardService;

    public DashboardController(EmployeeRepository employeeRepository,
                               JobRepository jobRepository,
                               LeaveRequestRepository leaveRequestRepository,
                               PayrollRepository payrollRepository,
                               ApplicationRepository applicationRepository,
                               DashboardService dashboardService) {
        this.employeeRepository = employeeRepository;
        this.jobRepository = jobRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.payrollRepository = payrollRepository;
        this.applicationRepository = applicationRepository;
        this.dashboardService = dashboardService;
    }

    @GetMapping("/api/dashboard/summary")
    public Map<String, Object> summary() {
        long totalEmployees = employeeRepository.count();
        long totalJobs = jobRepository.count();
        long pendingLeave = leaveRequestRepository.findAll().stream().filter(l -> "Pending".equalsIgnoreCase(l.getStatus())).count();
        long totalPayrolls = payrollRepository.count();
        long totalApplications = applicationRepository.count();
        return Map.of(
                "employees", totalEmployees,
                "jobs", totalJobs,
                "pendingLeave", pendingLeave,
                "payrolls", totalPayrolls,
                "applications", totalApplications
        );
    }

    @GetMapping("/api/dashboard/admin-chart-data")
    public Map<String,Object> adminChartData(){
        return dashboardService.adminChartData();
    }
}

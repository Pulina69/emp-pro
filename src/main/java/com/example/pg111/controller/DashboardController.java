package com.example.pg111.controller;

import com.example.pg111.repository.*;
import com.example.pg111.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

}

package com.example.pg111.service;

import com.example.pg111.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Supplier;

@Service
public class DashboardService {
    private final EmployeeRepository employeeRepository;
    private final ApplicationRepository applicationRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final JobRepository jobRepository;
    private final DepartmentRepository departmentRepository;

    public DashboardService(EmployeeRepository employeeRepository,
                             ApplicationRepository applicationRepository,
                             LeaveRequestRepository leaveRequestRepository,
                             PerformanceReviewRepository performanceReviewRepository,
                             JobRepository jobRepository,
                             DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.applicationRepository = applicationRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.jobRepository = jobRepository;
        this.departmentRepository = departmentRepository;
    }

}

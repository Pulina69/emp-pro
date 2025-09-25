package com.example.pg111.controller;

import com.example.pg111.repository.ApplicationRepository;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import com.example.pg111.repository.JobRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

@RestController
public class HrDashboardController {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;

    public HrDashboardController(EmployeeRepository employeeRepository,
                                 LeaveRequestRepository leaveRequestRepository,
                                 ApplicationRepository applicationRepository,
                                 JobRepository jobRepository) {
        this.employeeRepository = employeeRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.applicationRepository = applicationRepository;
        this.jobRepository = jobRepository;
    }

    @GetMapping("/api/dashboard/hr")
    public Map<String,Object> hrSummary(){
        YearMonth current = YearMonth.now();
        LocalDate start = current.atDay(1);
        LocalDate end = current.atEndOfMonth();

        long totalEmployees = employeeRepository.count();
        long newHiresThisMonth = employeeRepository.countByStartDateBetween(start, end);
        long pendingLeave = leaveRequestRepository.countByStatusIgnoreCase("Pending");
        long openPositions = jobRepository.count(); // placeholder

        // Upcoming onboarding: employees whose startDate is after today (next 30 days)
        List<?> upcoming = employeeRepository.findTop5ByStartDateAfterOrderByStartDateAsc(LocalDate.now());

        long newApplications = applicationRepository.count(); // simplistic

        return Map.of(
                "totalEmployees", totalEmployees,
                "newHires", newHiresThisMonth,
                "pendingLeave", pendingLeave,
                "openPositions", openPositions,
                "upcomingOnboarding", upcoming,
                "newApplications", newApplications
        );
    }
}

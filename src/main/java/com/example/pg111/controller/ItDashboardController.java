package com.example.pg111.controller;

import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.SystemLogRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class ItDashboardController {
    private final EmployeeRepository employeeRepository;
    private final SystemLogRepository systemLogRepository;
    private final LeaveRequestRepository leaveRequestRepository;

    public ItDashboardController(EmployeeRepository employeeRepository,
                                 SystemLogRepository systemLogRepository,
                                 LeaveRequestRepository leaveRequestRepository) {
        this.employeeRepository = employeeRepository;
        this.systemLogRepository = systemLogRepository;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    @GetMapping("/api/it-dashboard/summary")
    public Map<String,Object> summary(){
        long activeUsers = employeeRepository.count();
        long loginEventsToday = systemLogRepository.countByActionContainingIgnoreCase("login");
        long leaveApprovals = systemLogRepository.countByActionContainingIgnoreCase("approve leave");
        long pendingLeaves = leaveRequestRepository.findAll().stream().filter(l->"Pending".equalsIgnoreCase(l.getStatus())).count();
        return Map.of(
                "activeUsers", activeUsers,
                "loginEvents", loginEventsToday,
                "leaveApprovals", leaveApprovals,
                "pendingLeaves", pendingLeaves
        );
    }

    @GetMapping("/api/it-dashboard/logs")
    public List<Map<String,Object>> latestLogs(){
        List<Map<String,Object>> list = new ArrayList<>();
        systemLogRepository.findTop10ByOrderByTimestampDesc().forEach(l -> {
            list.add(Map.of(
                    "id", l.getId(),
                    "username", l.getUsername(),
                    "action", l.getAction(),
                    "timestamp", l.getTimestamp(),
                    "details", l.getDetails()
            ));
        });
        return list;
    }
}
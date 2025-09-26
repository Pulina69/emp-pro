package com.example.pg111.controller;

import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.SystemLogRepository;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class ItDashboardController {
    private final EmployeeRepository employeeRepository;
    private final SystemLogRepository systemLogRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final UserRepository userRepository;

    public ItDashboardController(EmployeeRepository employeeRepository,
                                 SystemLogRepository systemLogRepository,
                                 LeaveRequestRepository leaveRequestRepository,
                                 UserRepository userRepository) {
        this.employeeRepository = employeeRepository;
        this.systemLogRepository = systemLogRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/api/it-dashboard/summary")
    public Map<String,Object> summary(){
        long totalEmployees = employeeRepository.count();
        long totalUsers = userRepository.count();
        long activeAccounts = userRepository.countByStatusIgnoreCase("Active");
        long inactiveAccounts = userRepository.countByStatusIgnoreCase("Inactive");
        long lockedAccounts = userRepository.countByStatusIgnoreCase("Locked");
        long loginEventsToday = systemLogRepository.countByActionContainingIgnoreCase("login");
        long leaveApprovals = systemLogRepository.countByActionContainingIgnoreCase("approve leave");
        long pendingLeaves = leaveRequestRepository.findAll().stream().filter(l->"Pending".equalsIgnoreCase(l.getStatus())).count();

        Map<String,Object> map = new LinkedHashMap<>();
        map.put("totalEmployees", totalEmployees);
        map.put("totalUsers", totalUsers);
        map.put("activeAccounts", activeAccounts);
        map.put("inactiveAccounts", inactiveAccounts);
        map.put("lockedAccounts", lockedAccounts);
        map.put("loginEvents", loginEventsToday);
        map.put("leaveApprovals", leaveApprovals);
        map.put("pendingLeaves", pendingLeaves);
        return map;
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
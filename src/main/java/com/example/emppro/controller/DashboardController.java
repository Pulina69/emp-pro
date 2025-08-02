package com.example.emppro.controller;

import org.springframework.web.bind.annotation.*;
import com.example.emppro.service.*;
import com.example.emppro.model.DashboardStats;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    private final EmployeeService employeeService;
    private final AttendanceService attendanceService;
    private final LeaveService leaveService;
    private final PayrollService payrollService;
    
    public DashboardController(EmployeeService employeeService, 
                             AttendanceService attendanceService, 
                             LeaveService leaveService, 
                             PayrollService payrollService) {
        this.employeeService = employeeService;
        this.attendanceService = attendanceService;
        this.leaveService = leaveService;
        this.payrollService = payrollService;
    }
    
    @GetMapping("/stats")
    public DashboardStats getDashboardStats() {
        DashboardStats stats = new DashboardStats();
        stats.totalEmployees = employeeService.getTotalEmployees();
        stats.activeEmployees = employeeService.getActiveEmployees();
        stats.pendingLeaveRequests = leaveService.getPendingLeaveRequests().size();
        stats.todayAttendance = attendanceService.getAllAttendance().stream()
            .filter(a -> a.getDate().equals(LocalDate.now()))
            .count();
        return stats;
    }
}

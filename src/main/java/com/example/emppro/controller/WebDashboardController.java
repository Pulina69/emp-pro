package com.example.emppro.controller;

import com.example.emppro.service.EmployeeService;
import com.example.emppro.service.AttendanceService;
import com.example.emppro.service.LeaveService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;

@Controller
public class WebDashboardController {
    
    private final EmployeeService employeeService;
    private final AttendanceService attendanceService;
    private final LeaveService leaveService;
    
    public WebDashboardController(EmployeeService employeeService, 
                                 AttendanceService attendanceService, 
                                 LeaveService leaveService) {
        this.employeeService = employeeService;
        this.attendanceService = attendanceService;
        this.leaveService = leaveService;
    }
    
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalEmployees", employeeService.getTotalEmployees());
        model.addAttribute("activeEmployees", employeeService.getActiveEmployees());
        model.addAttribute("pendingLeaveRequests", leaveService.getPendingLeaveRequests().size());
        model.addAttribute("todayAttendance", attendanceService.getAllAttendance().stream()
            .filter(a -> a.getDate().equals(LocalDate.now())).count());
        return "dashboard";
    }
}

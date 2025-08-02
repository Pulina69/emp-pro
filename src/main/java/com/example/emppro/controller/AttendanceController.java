package com.example.emppro.controller;

import com.example.emppro.model.Attendance;
import com.example.emppro.service.AttendanceService;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
    
    private final AttendanceService attendanceService;
    
    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }
    
    @GetMapping
    public List<Attendance> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }
    
    @GetMapping("/employee/{employeeId}")
    public List<Attendance> getAttendanceByEmployeeId(@PathVariable String employeeId) {
        return attendanceService.getAttendanceByEmployeeId(employeeId);
    }
    
    @PostMapping("/checkin/{employeeId}")
    public Attendance checkIn(@PathVariable String employeeId) {
        return attendanceService.checkIn(employeeId);
    }
    
    @PostMapping("/checkout/{employeeId}")
    public Attendance checkOut(@PathVariable String employeeId) {
        return attendanceService.checkOut(employeeId);
    }
    
    @PostMapping
    public Attendance createAttendance(@RequestBody Attendance attendance) {
        return attendanceService.saveAttendance(attendance);
    }
    
    @GetMapping("/employee/{employeeId}/range")
    public List<Attendance> getAttendanceByDateRange(
            @PathVariable String employeeId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return attendanceService.getAttendanceByDateRange(
            employeeId, 
            LocalDate.parse(startDate), 
            LocalDate.parse(endDate)
        );
    }
    
    @GetMapping("/employee/{employeeId}/percentage")
    public double getAttendancePercentage(
            @PathVariable String employeeId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return attendanceService.getAttendancePercentage(
            employeeId, 
            LocalDate.parse(startDate), 
            LocalDate.parse(endDate)
        );
    }
}

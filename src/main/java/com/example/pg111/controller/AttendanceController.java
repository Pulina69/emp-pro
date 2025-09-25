
package com.example.pg111.controller;

import com.example.pg111.model.Attendance;
import com.example.pg111.service.AttendanceService;
import com.example.pg111.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.time.*;
import org.springframework.http.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;
    private final EmployeeService employeeService;

    public AttendanceController(AttendanceService attendanceService, EmployeeService employeeService) {
        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Attendance> getAllAttendance() { return attendanceService.getAllAttendance(); }

    @GetMapping("/day")
    public List<Attendance> getAttendanceForDay(@RequestParam("date") String date) {
        LocalDate day = LocalDate.parse(date);
        return attendanceService.getAttendanceForDate(day);
    }

    @GetMapping("/day/with-absent")
    public List<Attendance> getAttendanceWithAbsent(@RequestParam("date") String date) {
        LocalDate day = LocalDate.parse(date);
        return attendanceService.getAttendanceWithAbsentFilled(day, employeeService.getAllEmployees());
    }

    @GetMapping(value = "/day/export", produces = "text/csv")
    public ResponseEntity<String> exportDay(@RequestParam("date") String date) {
        LocalDate day = LocalDate.parse(date);
        String csv = attendanceService.exportCsvForDate(day);
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=attendance-"+day+".csv");
        return new ResponseEntity<>(csv, headers, HttpStatus.OK);
    }

    @PostMapping
    public Attendance addAttendance(@RequestBody Attendance attendance) {
        return attendanceService.addAttendance(attendance);
    }

    @PostMapping("/check-in")
    public Attendance checkIn(@RequestParam String employeeId) {
        return attendanceService.checkIn(employeeId);
    }

    @PostMapping("/check-out")
    public Attendance checkOut(@RequestParam String employeeId) {
        return attendanceService.checkOut(employeeId);
    }
}

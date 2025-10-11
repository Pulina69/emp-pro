
package com.example.pg111.controller;

import com.example.pg111.model.Attendance;
import com.example.pg111.service.AttendanceService;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.repository.EmployeeRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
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
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public AttendanceController(AttendanceService attendanceService, EmployeeService employeeService,
                                EmployeeRepository employeeRepository, UserRepository userRepository) {
        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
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

    @GetMapping("/{id}")
    public Attendance getAttendanceById(@PathVariable Integer id) {
        return attendanceService.getAttendanceById(id);
    }

    @PutMapping("/{id}")
    public Attendance updateAttendance(@PathVariable Integer id, @RequestBody Attendance attendance) {
        attendance.setId(id);
        return attendanceService.updateAttendance(attendance);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Integer id) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/summary")
    public java.util.Map<String, Integer> mySummary(HttpSession session, HttpServletRequest request) {
        String employeeId = resolveEmployeeId(session, request);
        java.util.Map<String, Integer> out = new java.util.HashMap<>();
        out.put("present", 0);
        out.put("absent", 0);
        out.put("late", 0);
        out.put("onLeave", 0);
        if (employeeId == null) return out;
        var empOpt = employeeRepository.findById(employeeId);
        if (empOpt.isEmpty()) return out;
        java.time.YearMonth ym = java.time.YearMonth.now();
        java.time.LocalDate start = ym.atDay(1);
        java.time.LocalDate end = ym.atEndOfMonth();
        for (var att : attendanceService.getAllAttendance()) {
            if (att.getEmployee()!=null && employeeId.equals(att.getEmployee().getId())
                && !att.getDate().isBefore(start) && !att.getDate().isAfter(end)) {
                String s = att.getStatus()==null?"":att.getStatus();
                if ("Present".equalsIgnoreCase(s)) out.put("present", out.get("present")+1);
                else if ("Absent".equalsIgnoreCase(s)) out.put("absent", out.get("absent")+1);
                else if ("Late".equalsIgnoreCase(s)) out.put("late", out.get("late")+1);
                else if ("On Leave".equalsIgnoreCase(s)) out.put("onLeave", out.get("onLeave")+1);
            }
        }
        return out;
    }

    private String resolveEmployeeId(HttpSession session, HttpServletRequest request) {
        Object sid = session.getAttribute("employeeId");
        if (sid != null) return String.valueOf(sid);
        Object uname = session.getAttribute("username");
        if (uname != null) {
            var u = userRepository.findById(String.valueOf(uname));
            if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
        }
        if (request.getCookies()!=null) {
            for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
            for (var c: request.getCookies()) if ("username".equals(c.getName())) {
                String cookieUsername = c.getValue();
                var u = userRepository.findById(cookieUsername);
                if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
            }
        }
        return null;
    }
}

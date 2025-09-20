package com.example.pg111.controller;

import com.example.pg111.entity.Attendance;
import com.example.pg111.service.AttendanceService;
import com.example.pg111.service.PermissionService;
import com.example.pg111.security.RolePermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {
    
    @Autowired
    private AttendanceService attendanceService;
    
    @Autowired
    private PermissionService permissionService;
    
    // Show attendance page
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessAttendanceModule(authentication.principal)")
    public String attendancePage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        // Get today's attendance summary
        Map<String, Long> summary = attendanceService.getTodayAttendanceSummary();
        model.addAttribute("attendanceSummary", summary);
        
        // Get today's attendance records
        List<Attendance> todayAttendance = attendanceService.getAttendanceByDate(LocalDate.now());
        model.addAttribute("todayAttendance", todayAttendance);
        
        return "attendance/attendance";
    }
    
    // Show daily attendance page
    @GetMapping("/daily")
    @PreAuthorize("@permissionService.canAccessAttendanceModule(authentication.principal)")
    public String dailyAttendancePage(@RequestParam(required = false) String date, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        
        LocalDate targetDate = date != null ? LocalDate.parse(date) : LocalDate.now();
        List<Attendance> attendanceRecords = attendanceService.getAttendanceByDate(targetDate);
        model.addAttribute("attendanceRecords", attendanceRecords);
        model.addAttribute("selectedDate", targetDate.toString());
        return "attendance/daily-attendance";
    }
    
    // Show leave management page
    @GetMapping("/leave")
    @PreAuthorize("@permissionService.hasAnyPermission(authentication.principal, '" + 
                  RolePermissions.LEAVE_REQUEST + "', '" + RolePermissions.LEAVE_APPROVE + "', '" + RolePermissions.LEAVE_MANAGE + "')")
    public String leaveManagementPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "attendance/leave-management";
    }
    
    // Process check-in form
    @PostMapping("/checkin")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_MARK + "')")
    public String processCheckIn(@RequestParam Long employeeId, org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        try {
            LocalTime currentTime = LocalTime.now();
            attendanceService.markCheckIn(employeeId, currentTime);
            redirectAttributes.addFlashAttribute("message", "Check-in successful!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Check-in failed: " + e.getMessage());
        }
        return "redirect:/attendance";
    }
    
    // Process check-out form
    @PostMapping("/checkout")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_MARK + "')")
    public String processCheckOut(@RequestParam Long employeeId, org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        try {
            LocalTime currentTime = LocalTime.now();
            attendanceService.markCheckOut(employeeId, currentTime);
            redirectAttributes.addFlashAttribute("message", "Check-out successful!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Check-out failed: " + e.getMessage());
        }
        return "redirect:/attendance";
    }
    
    // Process absence marking
    @PostMapping("/absent")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_ALL + "')")
    public String markAbsentForm(@RequestParam Long employeeId,
                                @RequestParam String date,
                                @RequestParam(required = false) String reason,
                                org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        try {
            LocalDate absenceDate = LocalDate.parse(date);
            attendanceService.markAbsent(employeeId, absenceDate, reason);
            redirectAttributes.addFlashAttribute("message", "Employee marked as absent");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error marking absence: " + e.getMessage());
        }
        return "redirect:/attendance/daily?date=" + date;
    }
    
    // REST API Endpoints
    
    // Mark check-in
    @PostMapping("/api/checkin")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_MARK + "')")
    @ResponseBody
    public ResponseEntity<String> markCheckIn(@RequestParam Long employeeId) {
        try {
            LocalTime currentTime = LocalTime.now();
            attendanceService.markCheckIn(employeeId, currentTime);
            return ResponseEntity.ok("Check-in successful");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Mark check-out
    @PostMapping("/api/checkout")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_MARK + "')")
    @ResponseBody
    public ResponseEntity<String> markCheckOut(@RequestParam Long employeeId) {
        try {
            LocalTime currentTime = LocalTime.now();
            attendanceService.markCheckOut(employeeId, currentTime);
            return ResponseEntity.ok("Check-out successful");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Get today's attendance
    @GetMapping("/api/today")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_ALL + "')")
    @ResponseBody
    public ResponseEntity<List<Attendance>> getTodayAttendance() {
        List<Attendance> attendance = attendanceService.getAttendanceByDate(LocalDate.now());
        return ResponseEntity.ok(attendance);
    }
    
    // Get attendance summary
    @GetMapping("/api/summary")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_ALL + "')")
    @ResponseBody
    public ResponseEntity<Map<String, Long>> getAttendanceSummary() {
        Map<String, Long> summary = attendanceService.getTodayAttendanceSummary();
        return ResponseEntity.ok(summary);
    }
    
    // Get employee attendance for date range
    @GetMapping("/api/employee/{employeeId}")
    @PreAuthorize("@permissionService.hasAnyPermission(authentication.principal, '" + 
                  RolePermissions.ATTENDANCE_VIEW_ALL + "', '" + RolePermissions.ATTENDANCE_VIEW_OWN + "')")
    @ResponseBody
    public ResponseEntity<List<Attendance>> getEmployeeAttendance(
            @PathVariable Long employeeId,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            // TODO: Add logic to check if user can view this employee's data (for VIEW_OWN permission)
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<Attendance> attendance = attendanceService.getEmployeeAttendance(employeeId, start, end);
            return ResponseEntity.ok(attendance);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Mark employee as absent
    @PostMapping("/api/absent")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_ALL + "')")
    @ResponseBody
    public ResponseEntity<String> markAbsent(@RequestParam Long employeeId,
                                            @RequestParam String date,
                                            @RequestParam(required = false) String reason) {
        try {
            LocalDate absenceDate = LocalDate.parse(date);
            attendanceService.markAbsent(employeeId, absenceDate, reason);
            return ResponseEntity.ok("Employee marked as absent");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Update attendance status
    @PutMapping("/api/{attendanceId}/status")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_ALL + "')")
    @ResponseBody
    public ResponseEntity<String> updateAttendanceStatus(@PathVariable Long attendanceId,
                                                        @RequestParam String status,
                                                        @RequestParam(required = false) String notes) {
        try {
            attendanceService.updateAttendanceStatus(attendanceId, status, notes);
            return ResponseEntity.ok("Attendance status updated");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // Get attendance by date
    @GetMapping("/api/date/{date}")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_ALL + "')")
    @ResponseBody
    public ResponseEntity<List<Attendance>> getAttendanceByDate(@PathVariable String date) {
        try {
            LocalDate targetDate = LocalDate.parse(date);
            List<Attendance> attendance = attendanceService.getAttendanceByDate(targetDate);
            return ResponseEntity.ok(attendance);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Get working hours for employee
    @GetMapping("/api/working-hours/{employeeId}")
    @PreAuthorize("@permissionService.hasAnyPermission(authentication.principal, '" + 
                  RolePermissions.ATTENDANCE_VIEW_ALL + "', '" + RolePermissions.ATTENDANCE_VIEW_OWN + "')")
    @ResponseBody
    public ResponseEntity<BigDecimal> getWorkingHours(@PathVariable Long employeeId,
                                                     @RequestParam String startDate,
                                                     @RequestParam String endDate) {
        try {
            // TODO: Add logic to check if user can view this employee's data (for VIEW_OWN permission)
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            BigDecimal totalHours = attendanceService.getTotalWorkingHours(employeeId, start, end);
            return ResponseEntity.ok(totalHours);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // Get current user's attendance
    @GetMapping("/api/my-attendance")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.ATTENDANCE_VIEW_OWN + "')")
    @ResponseBody
    public ResponseEntity<List<Attendance>> getCurrentUserAttendance(@RequestParam String startDate,
                                                                   @RequestParam String endDate) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            // TODO: Get actual employee ID from authenticated user
            Long employeeId = 1L; // Placeholder
            
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);
            List<Attendance> attendance = attendanceService.getEmployeeAttendance(employeeId, start, end);
            return ResponseEntity.ok(attendance);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}

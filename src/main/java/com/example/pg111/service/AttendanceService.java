package com.example.pg111.service;

import com.example.pg111.entity.Attendance;
import com.example.pg111.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import java.util.HashMap;

@Service
public class AttendanceService {
    
    @Autowired
    private AttendanceRepository attendanceRepository;
    
    // Mark check-in
    public Attendance markCheckIn(Long employeeId, LocalTime checkInTime) {
        LocalDate today = LocalDate.now();
        
        // Check if attendance already exists for today
        Optional<Attendance> existingAttendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, today);
        
        if (existingAttendance.isPresent()) {
            throw new IllegalStateException("Employee has already checked in today");
        }
        
        Attendance attendance = new Attendance();
        attendance.setEmployee(new com.example.pg111.entity.Employee());
        attendance.getEmployee().setEmployeeId(employeeId);
        attendance.setAttendanceDate(today);
        attendance.setCheckInTime(checkInTime);
        attendance.setStatus("Present");
        
        return attendanceRepository.save(attendance);
    }
    
    // Mark check-out
    public Attendance markCheckOut(Long employeeId, LocalTime checkOutTime) {
        LocalDate today = LocalDate.now();
        
        Optional<Attendance> attendanceOpt = attendanceRepository.findByEmployeeIdAndDate(employeeId, today);
        
        if (!attendanceOpt.isPresent()) {
            throw new IllegalStateException("No check-in record found for today");
        }
        
        Attendance attendance = attendanceOpt.get();
        if (attendance.getCheckOutTime() != null) {
            throw new IllegalStateException("Employee has already checked out today");
        }
        
        attendance.setCheckOutTime(checkOutTime);
        
        // Calculate working hours
        if (attendance.getCheckInTime() != null) {
            Duration duration = Duration.between(attendance.getCheckInTime(), checkOutTime);
            double hours = duration.toMinutes() / 60.0;
            attendance.setWorkingHours(BigDecimal.valueOf(hours).setScale(2, RoundingMode.HALF_UP));
        }
        
        return attendanceRepository.save(attendance);
    }
    
    // Get attendance for a specific date
    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByAttendanceDate(date);
    }
    
    // Get employee attendance for date range
    public List<Attendance> getEmployeeAttendance(Long employeeId, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeIdAndDateRange(employeeId, startDate, endDate);
    }
    
    // Get today's attendance summary
    public Map<String, Long> getTodayAttendanceSummary() {
        LocalDate today = LocalDate.now();
        List<Object[]> summary = attendanceRepository.getAttendanceSummaryByDate(today);
        
        Map<String, Long> result = new HashMap<>();
        result.put("Present", 0L);
        result.put("Absent", 0L);
        result.put("Late", 0L);
        
        for (Object[] row : summary) {
            String status = (String) row[0];
            Long count = (Long) row[1];
            result.put(status, count);
        }
        
        return result;
    }
    
    // Get employees present today
    public List<Attendance> getPresentEmployeesToday() {
        return attendanceRepository.findPresentEmployeesByDate(LocalDate.now());
    }
    
    // Get employees absent today
    public List<Attendance> getAbsentEmployeesToday() {
        return attendanceRepository.findAbsentEmployeesByDate(LocalDate.now());
    }
    
    // Calculate total working hours for employee in a period
    public BigDecimal getTotalWorkingHours(Long employeeId, LocalDate startDate, LocalDate endDate) {
        BigDecimal total = attendanceRepository.getTotalWorkingHours(employeeId, startDate, endDate);
        return total != null ? total : BigDecimal.ZERO;
    }
    
    // Mark employee as absent
    public void markAbsent(Long employeeId, LocalDate date, String reason) {
        // Check if attendance already exists
        Optional<Attendance> existingAttendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, date);
        
        if (existingAttendance.isPresent()) {
            throw new IllegalStateException("Attendance record already exists for this date");
        }
        
        Attendance attendance = new Attendance();
        attendance.setEmployee(new com.example.pg111.entity.Employee());
        attendance.getEmployee().setEmployeeId(employeeId);
        attendance.setAttendanceDate(date);
        attendance.setStatus("Absent");
        attendance.setNotes(reason);
        
        attendanceRepository.save(attendance);
    }
    
    // Update attendance status
    public Attendance updateAttendanceStatus(Long attendanceId, String status, String notes) {
        Optional<Attendance> attendanceOpt = attendanceRepository.findById(attendanceId);
        
        if (!attendanceOpt.isPresent()) {
            throw new IllegalArgumentException("Attendance record not found");
        }
        
        Attendance attendance = attendanceOpt.get();
        attendance.setStatus(status);
        attendance.setNotes(notes);
        
        return attendanceRepository.save(attendance);
    }
}

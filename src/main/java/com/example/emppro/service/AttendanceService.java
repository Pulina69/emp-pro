package com.example.emppro.service;

import com.example.emppro.model.Attendance;
import com.example.emppro.model.AttendanceStatus;
import com.example.emppro.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttendanceService {
    
    private final AttendanceRepository attendanceRepository;
    
    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }
    
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }
    
    public List<Attendance> getAttendanceByEmployeeId(String employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }
    
    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }
    
    public Attendance checkIn(String employeeId) {
        LocalDate today = LocalDate.now();
        List<Attendance> todayAttendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, today);
        
        if (!todayAttendance.isEmpty()) {
            throw new RuntimeException("Already checked in today");
        }
        
        Attendance attendance = new Attendance(employeeId, today);
        attendance.setCheckInTime(LocalDateTime.now());
        attendance.setStatus(AttendanceStatus.PRESENT);
        
        return attendanceRepository.save(attendance);
    }
    
    public Attendance checkOut(String employeeId) {
        LocalDate today = LocalDate.now();
        List<Attendance> todayAttendance = attendanceRepository.findByEmployeeIdAndDate(employeeId, today);
        
        if (todayAttendance.isEmpty()) {
            throw new RuntimeException("Need to check in first");
        }
        
        Attendance attendance = todayAttendance.get(0);
        if (attendance.getCheckOutTime() != null) {
            throw new RuntimeException("Already checked out today");
        }
        
        attendance.setCheckOutTime(LocalDateTime.now());
        return attendanceRepository.save(attendance);
    }
    
    public List<Attendance> getAttendanceByDateRange(String employeeId, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, startDate, endDate);
    }
    
    public double getAttendancePercentage(String employeeId, LocalDate startDate, LocalDate endDate) {
        List<Attendance> attendances = getAttendanceByDateRange(employeeId, startDate, endDate);
        long totalDays = startDate.until(endDate).getDays() + 1;
        long presentDays = attendances.stream()
            .filter(a -> a.getStatus() == AttendanceStatus.PRESENT)
            .count();
        
        return totalDays > 0 ? (double) presentDays / totalDays * 100 : 0;
    }
}

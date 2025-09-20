package com.example.pg111.repository;

import com.example.pg111.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    
    // Find attendance by employee and date
    @Query("SELECT a FROM Attendance a WHERE a.employee.employeeId = :employeeId AND a.attendanceDate = :date")
    Optional<Attendance> findByEmployeeIdAndDate(Long employeeId, LocalDate date);
    
    // Find attendance by employee for date range
    @Query("SELECT a FROM Attendance a WHERE a.employee.employeeId = :employeeId " +
           "AND a.attendanceDate BETWEEN :startDate AND :endDate ORDER BY a.attendanceDate DESC")
    List<Attendance> findByEmployeeIdAndDateRange(Long employeeId, LocalDate startDate, LocalDate endDate);
    
    // Find all attendance for a specific date
    List<Attendance> findByAttendanceDate(LocalDate date);
    
    // Find attendance by status
    List<Attendance> findByStatus(String status);
    
    // Count attendance by status for a date
    @Query("SELECT COUNT(a) FROM Attendance a WHERE a.attendanceDate = :date AND a.status = :status")
    long countByDateAndStatus(LocalDate date, String status);
    
    // Get today's attendance summary
    @Query("SELECT a.status, COUNT(a) FROM Attendance a WHERE a.attendanceDate = :date GROUP BY a.status")
    List<Object[]> getAttendanceSummaryByDate(LocalDate date);
    
    // Find employees present today
    @Query("SELECT a FROM Attendance a WHERE a.attendanceDate = :date AND a.status = 'Present'")
    List<Attendance> findPresentEmployeesByDate(LocalDate date);
    
    // Find employees absent today
    @Query("SELECT a FROM Attendance a WHERE a.attendanceDate = :date AND a.status = 'Absent'")
    List<Attendance> findAbsentEmployeesByDate(LocalDate date);
    
    // Calculate total working hours for employee in a period
    @Query("SELECT SUM(a.workingHours) FROM Attendance a WHERE a.employee.employeeId = :employeeId " +
           "AND a.attendanceDate BETWEEN :startDate AND :endDate")
    BigDecimal getTotalWorkingHours(Long employeeId, LocalDate startDate, LocalDate endDate);
}

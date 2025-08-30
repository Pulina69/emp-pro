package com.example.pg111.repository;

import com.example.pg111.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    
    // Find leave requests by employee
    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.employee.employeeId = :employeeId ORDER BY lr.requestDate DESC")
    List<LeaveRequest> findByEmployeeId(Long employeeId);
    
    // Find leave requests by status
    List<LeaveRequest> findByStatus(String status);
    
    // Find pending leave requests
    List<LeaveRequest> findByStatusOrderByRequestDateAsc(String status);
    
    // Find leave requests for approval by manager
    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.employee.manager.employeeId = :managerId AND lr.status = 'Pending'")
    List<LeaveRequest> findPendingRequestsByManagerId(Long managerId);
    
    // Find leave requests by date range
    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.startDate <= :endDate AND lr.endDate >= :startDate")
    List<LeaveRequest> findByDateRange(LocalDate startDate, LocalDate endDate);
    
    // Count leave requests by status
    long countByStatus(String status);
    
    // Find approved leave requests for a specific date (employees on leave)
    @Query("SELECT lr FROM LeaveRequest lr WHERE lr.status = 'Approved' " +
           "AND :date BETWEEN lr.startDate AND lr.endDate")
    List<LeaveRequest> findApprovedLeavesByDate(LocalDate date);
    
    // Get leave requests statistics
    @Query("SELECT lr.status, COUNT(lr) FROM LeaveRequest lr GROUP BY lr.status")
    List<Object[]> getLeaveRequestStatistics();
}

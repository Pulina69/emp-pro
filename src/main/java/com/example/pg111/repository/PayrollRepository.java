package com.example.pg111.repository;

import com.example.pg111.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    
    // Find payroll by employee and period
    @Query("SELECT p FROM Payroll p WHERE p.employee.employeeId = :employeeId " +
           "AND p.payPeriodMonth = :month AND p.payPeriodYear = :year")
    Optional<Payroll> findByEmployeeIdAndPeriod(Long employeeId, Integer month, Integer year);
    
    // Find payroll by employee
    @Query("SELECT p FROM Payroll p WHERE p.employee.employeeId = :employeeId ORDER BY p.payPeriodYear DESC, p.payPeriodMonth DESC")
    List<Payroll> findByEmployeeId(Long employeeId);
    
    // Find payroll by period
    @Query("SELECT p FROM Payroll p WHERE p.payPeriodMonth = :month AND p.payPeriodYear = :year")
    List<Payroll> findByPeriod(Integer month, Integer year);
    
    // Find payroll by status
    List<Payroll> findByStatus(String status);
    
    // Calculate total payroll for a period
    @Query("SELECT SUM(p.netSalary) FROM Payroll p WHERE p.payPeriodMonth = :month AND p.payPeriodYear = :year")
    Double getTotalPayrollByPeriod(Integer month, Integer year);
    
    // Get payroll statistics
    @Query("SELECT p.status, COUNT(p), SUM(p.netSalary) FROM Payroll p " +
           "WHERE p.payPeriodMonth = :month AND p.payPeriodYear = :year GROUP BY p.status")
    List<Object[]> getPayrollStatistics(Integer month, Integer year);
    
    // Find latest payroll records
    @Query("SELECT p FROM Payroll p ORDER BY p.payPeriodYear DESC, p.payPeriodMonth DESC")
    List<Payroll> findLatestPayrolls();
    
    // Calculate average salary
    @Query("SELECT AVG(p.netSalary) FROM Payroll p WHERE p.payPeriodMonth = :month AND p.payPeriodYear = :year")
    Double getAverageSalaryByPeriod(Integer month, Integer year);
}

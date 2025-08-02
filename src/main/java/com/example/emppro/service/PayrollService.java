package com.example.emppro.service;

import com.example.emppro.model.Employee;
import com.example.emppro.model.Payroll;
import com.example.emppro.model.Attendance;
import com.example.emppro.model.AttendanceStatus;
import com.example.emppro.repository.PayrollRepository;
import com.example.emppro.repository.EmployeeRepository;
import com.example.emppro.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PayrollService {
    
    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceRepository attendanceRepository;
    
    public PayrollService(PayrollRepository payrollRepository, 
                         EmployeeRepository employeeRepository,
                         AttendanceRepository attendanceRepository) {
        this.payrollRepository = payrollRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
    }
    
    public List<Payroll> getAllPayrolls() {
        return payrollRepository.findAll();
    }
    
    public List<Payroll> getPayrollsByEmployeeId(String employeeId) {
        return payrollRepository.findByEmployeeId(employeeId);
    }
    
    public List<Payroll> getPayrollsByMonthAndYear(int month, int year) {
        return payrollRepository.findByMonthAndYear(month, year);
    }
    
    public Payroll generatePayroll(String employeeId, int month, int year) {
        Optional<Employee> optionalEmployee = employeeRepository.findByEmployeeId(employeeId);
        if (!optionalEmployee.isPresent()) {
            throw new RuntimeException("Employee not found");
        }
        
        Employee employee = optionalEmployee.get();
        
        // Check if payroll already exists
        Optional<Payroll> existingPayroll = payrollRepository.findByEmployeeIdAndMonthAndYear(employeeId, month, year);
        if (existingPayroll.isPresent()) {
            throw new RuntimeException("Payroll already exists for this month");
        }
        
        Payroll payroll = new Payroll();
        payroll.setEmployeeId(employeeId);
        payroll.setMonth(month);
        payroll.setYear(year);
        payroll.setBasicSalary(employee.getSalary());
        
        // Calculate working days and present days
        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());
        
        List<Attendance> monthlyAttendance = attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, startDate, endDate);
        int presentDays = (int) monthlyAttendance.stream()
            .filter(a -> a.getStatus() == AttendanceStatus.PRESENT)
            .count();
        
        payroll.setWorkingDays(22); // Assume 22 working days
        payroll.setPresentDays(presentDays);
        
        // Simple calculation - in real app, this would be more complex
        if (employee.getSalary() != null) {
            BigDecimal dailySalary = employee.getSalary().divide(BigDecimal.valueOf(22), 2, BigDecimal.ROUND_HALF_UP);
            BigDecimal calculatedSalary = dailySalary.multiply(BigDecimal.valueOf(presentDays));
            
            payroll.setAllowances(BigDecimal.ZERO);
            payroll.setOvertime(BigDecimal.ZERO);
            payroll.setDeductions(BigDecimal.ZERO);
            payroll.setNetSalary(calculatedSalary);
        }
        
        return payrollRepository.save(payroll);
    }
}

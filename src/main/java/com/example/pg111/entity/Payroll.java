package com.example.pg111.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Payroll",
       uniqueConstraints = @UniqueConstraint(columnNames = {"EmployeeID", "PayPeriodMonth", "PayPeriodYear"}))
public class Payroll {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PayrollID")
    private Long payrollId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EmployeeID", nullable = false)
    private Employee employee;
    
    @Column(name = "PayPeriodMonth", nullable = false)
    private Integer payPeriodMonth;
    
    @Column(name = "PayPeriodYear", nullable = false)
    private Integer payPeriodYear;
    
    @Column(name = "WorkingDays", nullable = false)
    private Integer workingDays;
    
    @Column(name = "PresentDays", nullable = false)
    private Integer presentDays;
    
    @Column(name = "GrossSalary", nullable = false, precision = 10, scale = 2)
    private BigDecimal grossSalary;
    
    @Column(name = "TotalEarnings", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalEarnings;
    
    @Column(name = "TotalDeductions", precision = 10, scale = 2)
    private BigDecimal totalDeductions = BigDecimal.ZERO;
    
    @Column(name = "NetSalary", nullable = false, precision = 10, scale = 2)
    private BigDecimal netSalary;
    
    @Column(name = "OvertimeHours", precision = 4, scale = 2)
    private BigDecimal overtimeHours = BigDecimal.ZERO;
    
    @Column(name = "OvertimePay", precision = 10, scale = 2)
    private BigDecimal overtimePay = BigDecimal.ZERO;
    
    @Column(name = "Bonus", precision = 10, scale = 2)
    private BigDecimal bonus = BigDecimal.ZERO;
    
    @Column(name = "Tax", precision = 10, scale = 2)
    private BigDecimal tax = BigDecimal.ZERO;
    
    @Column(name = "SocialSecurity", precision = 10, scale = 2)
    private BigDecimal socialSecurity = BigDecimal.ZERO;
    
    @Column(name = "Status", length = 20)
    private String status = "Pending"; // Pending, Processed, Paid
    
    @Column(name = "ProcessedDate")
    private LocalDateTime processedDate;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ProcessedBy")
    private User processedBy;
    
    @Column(name = "PaidDate")
    private LocalDateTime paidDate;
    
    @Column(name = "PaymentMethod", length = 50)
    private String paymentMethod;
    
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
    
    // Default constructor
    public Payroll() {
        this.createdDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getPayrollId() { return payrollId; }
    public void setPayrollId(Long payrollId) { this.payrollId = payrollId; }
    
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    
    public Integer getPayPeriodMonth() { return payPeriodMonth; }
    public void setPayPeriodMonth(Integer payPeriodMonth) { this.payPeriodMonth = payPeriodMonth; }
    
    public Integer getPayPeriodYear() { return payPeriodYear; }
    public void setPayPeriodYear(Integer payPeriodYear) { this.payPeriodYear = payPeriodYear; }
    
    public Integer getWorkingDays() { return workingDays; }
    public void setWorkingDays(Integer workingDays) { this.workingDays = workingDays; }
    
    public Integer getPresentDays() { return presentDays; }
    public void setPresentDays(Integer presentDays) { this.presentDays = presentDays; }
    
    public BigDecimal getGrossSalary() { return grossSalary; }
    public void setGrossSalary(BigDecimal grossSalary) { this.grossSalary = grossSalary; }
    
    public BigDecimal getTotalEarnings() { return totalEarnings; }
    public void setTotalEarnings(BigDecimal totalEarnings) { this.totalEarnings = totalEarnings; }
    
    public BigDecimal getTotalDeductions() { return totalDeductions; }
    public void setTotalDeductions(BigDecimal totalDeductions) { this.totalDeductions = totalDeductions; }
    
    public BigDecimal getNetSalary() { return netSalary; }
    public void setNetSalary(BigDecimal netSalary) { this.netSalary = netSalary; }
    
    public BigDecimal getOvertimeHours() { return overtimeHours; }
    public void setOvertimeHours(BigDecimal overtimeHours) { this.overtimeHours = overtimeHours; }
    
    public BigDecimal getOvertimePay() { return overtimePay; }
    public void setOvertimePay(BigDecimal overtimePay) { this.overtimePay = overtimePay; }
    
    public BigDecimal getBonus() { return bonus; }
    public void setBonus(BigDecimal bonus) { this.bonus = bonus; }
    
    public BigDecimal getTax() { return tax; }
    public void setTax(BigDecimal tax) { this.tax = tax; }
    
    public BigDecimal getSocialSecurity() { return socialSecurity; }
    public void setSocialSecurity(BigDecimal socialSecurity) { this.socialSecurity = socialSecurity; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getProcessedDate() { return processedDate; }
    public void setProcessedDate(LocalDateTime processedDate) { this.processedDate = processedDate; }
    
    public User getProcessedBy() { return processedBy; }
    public void setProcessedBy(User processedBy) { this.processedBy = processedBy; }
    
    public LocalDateTime getPaidDate() { return paidDate; }
    public void setPaidDate(LocalDateTime paidDate) { this.paidDate = paidDate; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}

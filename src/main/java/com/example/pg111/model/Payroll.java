package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "payrolls")
public class Payroll {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "payroll_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@Column(name = "pay_period_start")
	private LocalDate periodStart;

	@Column(name = "pay_period_end")
	private LocalDate periodEnd;

	@Column(name = "basic_salary")
	private Double basicSalary;

	@Column(name = "allowances")
	private String allowances; // JSON text or simple string

	@Column(name = "deductions")
	private String deductions; // JSON text or simple string

	@Column(name = "net_salary")
	private Double netSalary;

	@Column(name = "status")
	private String status; // Pending, Paid

	public Payroll() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Employee getEmployee() { return employee; }
	public void setEmployee(Employee employee) { this.employee = employee; }
	public LocalDate getPeriodStart() { return periodStart; }
	public void setPeriodStart(LocalDate periodStart) { this.periodStart = periodStart; }
	public LocalDate getPeriodEnd() { return periodEnd; }
	public void setPeriodEnd(LocalDate periodEnd) { this.periodEnd = periodEnd; }
	public Double getBasicSalary() { return basicSalary; }
	public void setBasicSalary(Double basicSalary) { this.basicSalary = basicSalary; }
	public String getAllowances() { return allowances; }
	public void setAllowances(String allowances) { this.allowances = allowances; }
	public String getDeductions() { return deductions; }
	public void setDeductions(String deductions) { this.deductions = deductions; }
	public Double getNetSalary() { return netSalary; }
	public void setNetSalary(Double netSalary) { this.netSalary = netSalary; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
}

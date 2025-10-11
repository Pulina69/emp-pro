package com.example.pg111.model;

import jakarta.persistence.*;

@Entity
@Table(name = "leave_balances")
public class LeaveBalance {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "leave_balance_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@ManyToOne
	@JoinColumn(name = "leave_type_id")
	private LeaveType leaveType;

	@Column(name = "total_days")
	private Integer totalDays;

	@Column(name = "used_days")
	private Integer usedDays;

	public LeaveBalance() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Employee getEmployee() { return employee; }
	public void setEmployee(Employee employee) { this.employee = employee; }
	public LeaveType getLeaveType() { return leaveType; }
	public void setLeaveType(LeaveType leaveType) { this.leaveType = leaveType; }
	public Integer getTotalDays() { return totalDays; }
	public void setTotalDays(Integer totalDays) { this.totalDays = totalDays; }
	public Integer getUsedDays() { return usedDays; }
	public void setUsedDays(Integer usedDays) { this.usedDays = usedDays; }
}

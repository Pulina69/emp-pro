package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "attendance")
public class Attendance {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "attendance_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@Column(name = "attendance_date")
	private LocalDate date;

	@Column(name = "check_in_time")
	private LocalTime checkInTime;

	@Column(name = "check_out_time")
	private LocalTime checkOutTime;

	@Column(name = "status")
	private String status; // Present, Absent, On Leave

	public Attendance() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Employee getEmployee() { return employee; }
	public void setEmployee(Employee employee) { this.employee = employee; }
	public LocalDate getDate() { return date; }
	public void setDate(LocalDate date) { this.date = date; }
	public LocalTime getCheckInTime() { return checkInTime; }
	public void setCheckInTime(LocalTime checkInTime) { this.checkInTime = checkInTime; }
	public LocalTime getCheckOutTime() { return checkOutTime; }
	public void setCheckOutTime(LocalTime checkOutTime) { this.checkOutTime = checkOutTime; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
}

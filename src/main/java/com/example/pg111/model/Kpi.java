package com.example.pg111.model;

import jakarta.persistence.*;

@Entity
@Table(name = "kpis")
public class Kpi {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "kpi_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@Column(name = "kpi_name")
	private String name;

	@Column(name = "target")
	private String target;

	@Column(name = "actual")
	private String actual;

	@Column(name = "review_period")
	private String reviewPeriod;

	public Kpi() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Employee getEmployee() { return employee; }
	public void setEmployee(Employee employee) { this.employee = employee; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getTarget() { return target; }
	public void setTarget(String target) { this.target = target; }
	public String getActual() { return actual; }
	public void setActual(String actual) { this.actual = actual; }
	public String getReviewPeriod() { return reviewPeriod; }
	public void setReviewPeriod(String reviewPeriod) { this.reviewPeriod = reviewPeriod; }
}

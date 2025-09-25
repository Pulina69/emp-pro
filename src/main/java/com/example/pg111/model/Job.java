package com.example.pg111.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {
	@Id
	@Column(name = "job_id", length = 20)
	private String id;

	@Column(name = "job_title", nullable = false)
	private String title;

	@ManyToOne
	@JoinColumn(name = "department_id")
	private Department department;

	@Column(name = "job_description")
	private String description;

	public Job() {}

	public String getId() { return id; }
	public void setId(String id) { this.id = id; }
	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public Department getDepartment() { return department; }
	public void setDepartment(Department department) { this.department = department; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
}

package com.example.pg111.model;

import jakarta.persistence.*;

@Entity
@Table(name = "leave_types")
public class LeaveType {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "leave_type_id")
	private Integer id;

	@Column(name = "leave_type_name", nullable = false, unique = true)
	private String name;

	@Column(name = "description")
	private String description;

	public LeaveType() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }
}

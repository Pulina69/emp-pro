package com.example.pg111.model;

import jakarta.persistence.*;

@Entity
@Table(name = "departments")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "department_id")
	private Integer id;

	@Column(name = "department_name", nullable = false, unique = true)
	private String name;

	public Department() {}

	public Department(String name) { this.name = name; }

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
}

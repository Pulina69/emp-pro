package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "documents")
public class Document {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "document_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@Column(name = "document_type")
	private String type;

	@Column(name = "file_path")
	private String filePath;

	@Column(name = "upload_date")
	private LocalDateTime uploadDate;

	public Document() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Employee getEmployee() { return employee; }
	public void setEmployee(Employee employee) { this.employee = employee; }
	public String getType() { return type; }
	public void setType(String type) { this.type = type; }
	public String getFilePath() { return filePath; }
	public void setFilePath(String filePath) { this.filePath = filePath; }
	public LocalDateTime getUploadDate() { return uploadDate; }
	public void setUploadDate(LocalDateTime uploadDate) { this.uploadDate = uploadDate; }
}

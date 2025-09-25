package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "system_logs")
public class SystemLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "log_id")
	private Integer id;

	@Column(name = "username")
	private String username; // Keep simple: store username string

	@Column(name = "action")
	private String action;

	@Column(name = "log_timestamp")
	private LocalDateTime timestamp;

	@Column(name = "details")
	private String details;

	public SystemLog() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }
	public String getAction() { return action; }
	public void setAction(String action) { this.action = action; }
	public LocalDateTime getTimestamp() { return timestamp; }
	public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
	public String getDetails() { return details; }
	public void setDetails(String details) { this.details = details; }
}

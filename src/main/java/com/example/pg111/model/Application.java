package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "applications")
public class Application {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "application_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "job_id")
	private Job job;

	@Column(name = "candidate_name", nullable = false)
	private String candidateName;

	@Column(name = "candidate_email", nullable = false)
	private String candidateEmail;

	@Column(name = "application_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate applicationDate;

	@Column(name = "status")
	private String status; // Submitted, Interviewing, Offer Extended, Hired, Rejected

	@Column(name = "resume_path")
	private String resumePath;

	@Column(name = "skills")
	private String skills; // simple comma separated list

	public Application() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Job getJob() { return job; }
	public void setJob(Job job) { this.job = job; }
	public String getCandidateName() { return candidateName; }
	public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
	public String getCandidateEmail() { return candidateEmail; }
	public void setCandidateEmail(String candidateEmail) { this.candidateEmail = candidateEmail; }
	public LocalDate getApplicationDate() { return applicationDate; }
	public void setApplicationDate(LocalDate applicationDate) { this.applicationDate = applicationDate; }
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
	public String getResumePath() { return resumePath; }
	public void setResumePath(String resumePath) { this.resumePath = resumePath; }
	public String getSkills() { return skills; }
	public void setSkills(String skills) { this.skills = skills; }
}

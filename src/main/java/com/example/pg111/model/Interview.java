package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "interviews")
public class Interview {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "interview_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "application_id")
	private Application application;

	@ManyToOne
	@JoinColumn(name = "interviewer_id")
	private Employee interviewer;

	@Column(name = "interview_date")
	private LocalDateTime interviewDate;

	@Column(name = "interview_type")
	private String type;

	@Column(name = "feedback")
	private String feedback;

	@Column(name = "rating")
	private Double rating;

	public Interview() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Application getApplication() { return application; }
	public void setApplication(Application application) { this.application = application; }
	public Employee getInterviewer() { return interviewer; }
	public void setInterviewer(Employee interviewer) { this.interviewer = interviewer; }
	public LocalDateTime getInterviewDate() { return interviewDate; }
	public void setInterviewDate(LocalDateTime interviewDate) { this.interviewDate = interviewDate; }
	public String getType() { return type; }
	public void setType(String type) { this.type = type; }
	public String getFeedback() { return feedback; }
	public void setFeedback(String feedback) { this.feedback = feedback; }
	public Double getRating() { return rating; }
	public void setRating(Double rating) { this.rating = rating; }
}

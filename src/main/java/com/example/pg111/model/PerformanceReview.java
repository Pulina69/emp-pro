package com.example.pg111.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "performance_reviews")
public class PerformanceReview {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "review_id")
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	@ManyToOne
	@JoinColumn(name = "reviewer_id")
	private Employee reviewer;

	@Column(name = "review_date")
	private LocalDate reviewDate;

	@Column(name = "rating")
	private Double rating;

	@Column(name = "comments")
	private String comments;

	@Column(name = "goals")
	private String goals;

	public PerformanceReview() {}

	public Integer getId() { return id; }
	public void setId(Integer id) { this.id = id; }
	public Employee getEmployee() { return employee; }
	public void setEmployee(Employee employee) { this.employee = employee; }
	public Employee getReviewer() { return reviewer; }
	public void setReviewer(Employee reviewer) { this.reviewer = reviewer; }
	public LocalDate getReviewDate() { return reviewDate; }
	public void setReviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; }
	public Double getRating() { return rating; }
	public void setRating(Double rating) { this.rating = rating; }
	public String getComments() { return comments; }
	public void setComments(String comments) { this.comments = comments; }
	public String getGoals() { return goals; }
	public void setGoals(String goals) { this.goals = goals; }
}

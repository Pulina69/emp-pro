package com.example.pg111.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "PerformanceReviews")
public class PerformanceReview {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReviewID")
    private Long reviewId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EmployeeID", nullable = false)
    private Employee employee;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ReviewerID", nullable = false)
    private Employee reviewer;
    
    @Column(name = "ReviewPeriodStart", nullable = false)
    private LocalDate reviewPeriodStart;
    
    @Column(name = "ReviewPeriodEnd", nullable = false)
    private LocalDate reviewPeriodEnd;
    
    @Column(name = "OverallRating")
    private Double overallRating;
    
    @Column(name = "Goals", columnDefinition = "NVARCHAR(MAX)")
    private String goals;
    
    @Column(name = "Achievements", columnDefinition = "NVARCHAR(MAX)")
    private String achievements;
    
    @Column(name = "AreasForImprovement", columnDefinition = "NVARCHAR(MAX)")
    private String areasForImprovement;
    
    @Column(name = "Comments", columnDefinition = "NVARCHAR(MAX)")
    private String comments;
    
    @Column(name = "Status", length = 20)
    private String status = "Draft"; // Draft, Submitted, Completed
    
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
    
    @Column(name = "CompletedDate")
    private LocalDateTime completedDate;
    
    // Default constructor
    public PerformanceReview() {
        this.createdDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getReviewId() { return reviewId; }
    public void setReviewId(Long reviewId) { this.reviewId = reviewId; }
    
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    
    public Employee getReviewer() { return reviewer; }
    public void setReviewer(Employee reviewer) { this.reviewer = reviewer; }
    
    public LocalDate getReviewPeriodStart() { return reviewPeriodStart; }
    public void setReviewPeriodStart(LocalDate reviewPeriodStart) { this.reviewPeriodStart = reviewPeriodStart; }
    
    public LocalDate getReviewPeriodEnd() { return reviewPeriodEnd; }
    public void setReviewPeriodEnd(LocalDate reviewPeriodEnd) { this.reviewPeriodEnd = reviewPeriodEnd; }
    
    public Double getOverallRating() { return overallRating; }
    public void setOverallRating(Double overallRating) { this.overallRating = overallRating; }
    
    public String getGoals() { return goals; }
    public void setGoals(String goals) { this.goals = goals; }
    
    public String getAchievements() { return achievements; }
    public void setAchievements(String achievements) { this.achievements = achievements; }
    
    public String getAreasForImprovement() { return areasForImprovement; }
    public void setAreasForImprovement(String areasForImprovement) { this.areasForImprovement = areasForImprovement; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public LocalDateTime getCompletedDate() { return completedDate; }
    public void setCompletedDate(LocalDateTime completedDate) { this.completedDate = completedDate; }
}

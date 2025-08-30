package com.example.pg111.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "JobPostings")
public class JobPosting {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "JobID")
    private Long jobId;
    
    @Column(name = "JobTitle", nullable = false, length = 100)
    private String jobTitle;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DepartmentID", nullable = false)
    private Department department;
    
    @Column(name = "JobDescription", columnDefinition = "NVARCHAR(MAX)")
    private String jobDescription;
    
    @Column(name = "Requirements", columnDefinition = "NVARCHAR(MAX)")
    private String requirements;
    
    @Column(name = "Location", length = 100)
    private String location;
    
    @Column(name = "SalaryRange", length = 50)
    private String salaryRange;
    
    @Column(name = "PostedDate")
    private LocalDateTime postedDate;
    
    @Column(name = "ClosingDate")
    private LocalDate closingDate;
    
    @Column(name = "Status", length = 20)
    private String status = "Open"; // Open, Closed, On Hold
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PostedBy", nullable = false)
    private User postedBy;
    
    // Default constructor
    public JobPosting() {
        this.postedDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    
    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }
    
    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getSalaryRange() { return salaryRange; }
    public void setSalaryRange(String salaryRange) { this.salaryRange = salaryRange; }
    
    public LocalDateTime getPostedDate() { return postedDate; }
    public void setPostedDate(LocalDateTime postedDate) { this.postedDate = postedDate; }
    
    public LocalDate getClosingDate() { return closingDate; }
    public void setClosingDate(LocalDate closingDate) { this.closingDate = closingDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public User getPostedBy() { return postedBy; }
    public void setPostedBy(User postedBy) { this.postedBy = postedBy; }
}

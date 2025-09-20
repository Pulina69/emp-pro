package com.example.pg111.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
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
    
    @Column(name = "JobCode", unique = true, length = 20)
    private String jobCode;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DepartmentID", nullable = false)
    private Department department;
    
    @Column(name = "JobDescription", columnDefinition = "NVARCHAR(MAX)")
    private String jobDescription;
    
    @Column(name = "Requirements", columnDefinition = "NVARCHAR(MAX)")
    private String requirements;
    
    @Column(name = "Qualifications", columnDefinition = "NVARCHAR(MAX)")
    private String qualifications;
    
    @Column(name = "Location", length = 100)
    private String location;
    
    @Column(name = "EmploymentType", length = 20)
    private String employmentType;
    
    @Column(name = "SalaryRangeMin", precision = 10, scale = 2)
    private BigDecimal salaryRangeMin;
    
    @Column(name = "SalaryRangeMax", precision = 10, scale = 2)
    private BigDecimal salaryRangeMax;
    
    @Column(name = "ExperienceRequired", length = 50)
    private String experienceRequired;
    
    @Column(name = "NumberOfPositions")
    private Integer numberOfPositions = 1;
    
    @Column(name = "PostedDate")
    private LocalDateTime postedDate;
    
    @Column(name = "ClosingDate")
    private LocalDate closingDate;
    
    @Column(name = "Status", length = 20)
    private String status = "Open"; // Open, Closed, On Hold
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PostedBy", nullable = false)
    private User postedBy;
    
    @Column(name = "IsInternal")
    private Boolean isInternal = false;
    
    // Default constructor
    public JobPosting() {
        this.postedDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    
    public String getJobCode() { return jobCode; }
    public void setJobCode(String jobCode) { this.jobCode = jobCode; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    
    public String getJobDescription() { return jobDescription; }
    public void setJobDescription(String jobDescription) { this.jobDescription = jobDescription; }
    
    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }
    
    public String getQualifications() { return qualifications; }
    public void setQualifications(String qualifications) { this.qualifications = qualifications; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }
    
    public BigDecimal getSalaryRangeMin() { return salaryRangeMin; }
    public void setSalaryRangeMin(BigDecimal salaryRangeMin) { this.salaryRangeMin = salaryRangeMin; }
    
    public BigDecimal getSalaryRangeMax() { return salaryRangeMax; }
    public void setSalaryRangeMax(BigDecimal salaryRangeMax) { this.salaryRangeMax = salaryRangeMax; }
    
    public String getExperienceRequired() { return experienceRequired; }
    public void setExperienceRequired(String experienceRequired) { this.experienceRequired = experienceRequired; }
    
    public Integer getNumberOfPositions() { return numberOfPositions; }
    public void setNumberOfPositions(Integer numberOfPositions) { this.numberOfPositions = numberOfPositions; }
    
    public LocalDateTime getPostedDate() { return postedDate; }
    public void setPostedDate(LocalDateTime postedDate) { this.postedDate = postedDate; }
    
    public LocalDate getClosingDate() { return closingDate; }
    public void setClosingDate(LocalDate closingDate) { this.closingDate = closingDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public User getPostedBy() { return postedBy; }
    public void setPostedBy(User postedBy) { this.postedBy = postedBy; }
    
    public Boolean getIsInternal() { return isInternal; }
    public void setIsInternal(Boolean isInternal) { this.isInternal = isInternal; }
}

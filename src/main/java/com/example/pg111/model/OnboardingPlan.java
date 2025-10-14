package com.example.pg111.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "onboarding_plans")
public class OnboardingPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "plan_id")
    private Integer id;

    @Column(name = "plan_name", nullable = false)
    // validation removed
    private String planName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    @JsonIgnore
    private Application application; // optional, not serialized to avoid lazy issues

    @Column(name = "candidate_name", nullable = false)
    // validation removed
    private String candidateName;

    @Column(name = "position", nullable = false)
    // validation removed
    private String position;

    @Column(name = "department")
    // validation removed
    private String department;

    @Column(name = "manager")
    // validation removed
    private String manager;

    @Column(name = "start_date", nullable = false)
    // validation removed
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @Column(name = "duration_days", nullable = false)
    // validation removed
    private Integer durationDays;

    @Column(name = "location")
    // validation removed
    private String location;

    @Column(name = "email")
    // validation removed
    private String email;

    @Column(name = "phone")
    // validation removed
    private String phone;

    @Column(name = "status", nullable = false)
    // validation removed
    private String status;

    @Column(name = "notes")
    // validation removed
    private String notes;

    @Column(name = "created_at")
    private java.time.LocalDateTime createdAt;

    @PrePersist
    public void prePersist(){ if(createdAt == null){ createdAt = java.time.LocalDateTime.now(); } }

    public OnboardingPlan() {}

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public Application getApplication() { return application; }
    public void setApplication(Application application) { this.application = application; }

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getManager() { return manager; }
    public void setManager(String manager) { this.manager = manager; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public java.time.LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.time.LocalDateTime createdAt) { this.createdAt = createdAt; }
}

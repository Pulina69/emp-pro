package com.example.pg111.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "LeaveTypes")
public class LeaveType {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LeaveTypeID")
    private Long leaveTypeId;
    
    @Column(name = "LeaveTypeName", nullable = false, length = 50)
    private String leaveTypeName;
    
    @Column(name = "MaxDaysPerYear")
    private Integer maxDaysPerYear;
    
    @Column(name = "CarryForward")
    private Boolean carryForward = false;
    
    @Column(name = "RequiresApproval")
    private Boolean requiresApproval = true;
    
    @Column(name = "IsActive")
    private Boolean isActive = true;
    
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
    
    // Default constructor
    public LeaveType() {
        this.createdDate = LocalDateTime.now();
    }
    
    // Constructor with essential fields
    public LeaveType(String leaveTypeName, Integer maxDaysPerYear) {
        this();
        this.leaveTypeName = leaveTypeName;
        this.maxDaysPerYear = maxDaysPerYear;
    }
    
    // Getters and Setters
    public Long getLeaveTypeId() { return leaveTypeId; }
    public void setLeaveTypeId(Long leaveTypeId) { this.leaveTypeId = leaveTypeId; }
    
    public String getLeaveTypeName() { return leaveTypeName; }
    public void setLeaveTypeName(String leaveTypeName) { this.leaveTypeName = leaveTypeName; }
    
    public Integer getMaxDaysPerYear() { return maxDaysPerYear; }
    public void setMaxDaysPerYear(Integer maxDaysPerYear) { this.maxDaysPerYear = maxDaysPerYear; }
    
    public Boolean getCarryForward() { return carryForward; }
    public void setCarryForward(Boolean carryForward) { this.carryForward = carryForward; }
    
    public Boolean getRequiresApproval() { return requiresApproval; }
    public void setRequiresApproval(Boolean requiresApproval) { this.requiresApproval = requiresApproval; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}

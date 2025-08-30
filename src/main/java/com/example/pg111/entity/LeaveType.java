package com.example.pg111.entity;

import jakarta.persistence.*;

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
    
    @Column(name = "IsActive")
    private Boolean isActive = true;
    
    // Default constructor
    public LeaveType() {}
    
    // Constructor with essential fields
    public LeaveType(String leaveTypeName, Integer maxDaysPerYear) {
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
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}

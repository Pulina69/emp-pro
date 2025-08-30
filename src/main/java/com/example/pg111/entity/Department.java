package com.example.pg111.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Departments")
public class Department {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DepartmentID")
    private Long departmentId;
    
    @Column(name = "DepartmentName", nullable = false, length = 100)
    private String departmentName;
    
    @Column(name = "Description", length = 255)
    private String description;
    
    @Column(name = "IsActive")
    private Boolean isActive = true;
    
    // Default constructor
    public Department() {}
    
    // Constructor with essential fields
    public Department(String departmentName, String description) {
        this.departmentName = departmentName;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
    
    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}

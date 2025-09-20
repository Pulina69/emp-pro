package com.example.pg111.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Employees")
public class Employee {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EmployeeID")
    private Long employeeId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EmployeeDetailsID", nullable = false, unique = true)
    private EmployeeDetails employeeDetails;
    
    @Column(name = "EmployeeCode", unique = true, length = 20)
    private String employeeCode;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DepartmentID", nullable = false)
    private Department department;
    
    @Column(name = "Position", nullable = false, length = 100)
    private String position;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ManagerID")
    private Employee manager;
    
    @Column(name = "EmploymentType", length = 20)
    private String employmentType;
    
    @Column(name = "StartDate", nullable = false)
    private LocalDate startDate;
    
    @Column(name = "EndDate")
    private LocalDate endDate;
    
    @Column(name = "BasicSalary", precision = 10, scale = 2)
    private BigDecimal basicSalary;
    
    @Column(name = "MaritalStatus", length = 20)
    private String maritalStatus;
    
    @Column(name = "Nationality", length = 50)
    private String nationality;
    
    @Column(name = "IdentificationNumber", length = 50)
    private String identificationNumber;
    
    @Column(name = "IsActive")
    private Boolean isActive = true;
    
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
    
    @Column(name = "CreatedBy", length = 50)
    private String createdBy;
    
    @Column(name = "ModifiedDate")
    private LocalDateTime modifiedDate;
    
    @Column(name = "ModifiedBy", length = 50)
    private String modifiedBy;
    
    // Default constructor
    public Employee() {
        this.createdDate = LocalDateTime.now();
    }
    
    // Constructor with essential fields
    public Employee(EmployeeDetails employeeDetails, String position) {
        this();
        this.employeeDetails = employeeDetails;
        this.position = position;
    }
    
    // Helper methods
    public String getFullName() {
        return employeeDetails != null ? employeeDetails.getFullName() : "";
    }
    
    public String getEmail() {
        return employeeDetails != null ? employeeDetails.getEmail() : "";
    }
    
    public String getFirstName() {
        return employeeDetails != null ? employeeDetails.getFirstName() : "";
    }
    
    public String getLastName() {
        return employeeDetails != null ? employeeDetails.getLastName() : "";
    }
    
    // Getters and Setters
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    
    public EmployeeDetails getEmployeeDetails() { return employeeDetails; }
    public void setEmployeeDetails(EmployeeDetails employeeDetails) { this.employeeDetails = employeeDetails; }
    
    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
    
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public Employee getManager() { return manager; }
    public void setManager(Employee manager) { this.manager = manager; }
    
    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    public BigDecimal getBasicSalary() { return basicSalary; }
    public void setBasicSalary(BigDecimal basicSalary) { this.basicSalary = basicSalary; }
    
    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }
    
    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
    
    public String getIdentificationNumber() { return identificationNumber; }
    public void setIdentificationNumber(String identificationNumber) { this.identificationNumber = identificationNumber; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    
    public LocalDateTime getModifiedDate() { return modifiedDate; }
    public void setModifiedDate(LocalDateTime modifiedDate) { this.modifiedDate = modifiedDate; }
    
    public String getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }
}

package com.example.pg111.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "EmployeeDetails")
public class EmployeeDetails {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EmployeeDetailsID")
    private Long employeeDetailsId;
    
    @Column(name = "FirstName", nullable = false, length = 50)
    private String firstName;
    
    @Column(name = "LastName", nullable = false, length = 50)
    private String lastName;
    
    @Column(name = "Email", unique = true, nullable = false, length = 100)
    private String email;
    
    @Column(name = "Phone", length = 20)
    private String phone;
    
    @Column(name = "DateOfBirth")
    private LocalDate dateOfBirth;
    
    @Column(name = "Gender", length = 10)
    private String gender;
    
    @Column(name = "Address", length = 500)
    private String address;
    
    // Default constructor
    public EmployeeDetails() {}
    
    // Constructor with essential fields
    public EmployeeDetails(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
    
    // Helper method to get full name
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    // Getters and Setters
    public Long getEmployeeDetailsId() { return employeeDetailsId; }
    public void setEmployeeDetailsId(Long employeeDetailsId) { this.employeeDetailsId = employeeDetailsId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
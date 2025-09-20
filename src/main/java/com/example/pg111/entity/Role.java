package com.example.pg111.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Roles")
public class Role {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RoleID")
    private Long roleId;
    
    @Column(name = "RoleName", nullable = false, unique = true, length = 50)
    private String roleName;
    
    @Column(name = "Description", length = 255)
    private String description;
    
    @Column(name = "Permissions", columnDefinition = "NVARCHAR(MAX)")
    private String permissions; // JSON string for permissions
    
    @Column(name = "IsActive")
    private Boolean isActive = true;
    
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
    
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users;
    
    // Predefined role constants
    public static final String ADMIN = "ADMIN";
    public static final String HR = "HR";
    public static final String EMPLOYEE = "EMPLOYEE";
    public static final String FINANCE = "FINANCE";
    public static final String MANAGER = "MANAGER";
    public static final String RECRUITMENT = "RECRUITMENT";
    public static final String IT_ADMIN = "IT_ADMIN";
    
    // Default constructor
    public Role() {
        this.createdDate = LocalDateTime.now();
    }
    
    // Constructor with essential fields
    public Role(String roleName, String description) {
        this();
        this.roleName = roleName;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }
    
    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getPermissions() { return permissions; }
    public void setPermissions(String permissions) { this.permissions = permissions; }
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public List<User> getUsers() { return users; }
    public void setUsers(List<User> users) { this.users = users; }
}

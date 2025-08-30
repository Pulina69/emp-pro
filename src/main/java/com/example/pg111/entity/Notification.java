package com.example.pg111.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Notifications")
public class Notification {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NotificationID")
    private Long notificationId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UserID", nullable = false)
    private User user;
    
    @Column(name = "Title", nullable = false, length = 200)
    private String title;
    
    @Column(name = "Message", columnDefinition = "NVARCHAR(MAX)")
    private String message;
    
    @Column(name = "Type", length = 50)
    private String type; // APPROVAL, REMINDER, ALERT, INFO
    
    @Column(name = "Priority", length = 20)
    private String priority; // HIGH, MEDIUM, LOW
    
    @Column(name = "IsRead")
    private Boolean isRead = false;
    
    @Column(name = "CreatedDate")
    private LocalDateTime createdDate;
    
    @Column(name = "ReadDate")
    private LocalDateTime readDate;
    
    @Column(name = "RelatedEntityType", length = 50)
    private String relatedEntityType; // LEAVE_REQUEST, PAYROLL, PERFORMANCE_REVIEW, etc.
    
    @Column(name = "RelatedEntityId")
    private Long relatedEntityId;
    
    // Default constructor
    public Notification() {
        this.createdDate = LocalDateTime.now();
    }
    
    // Constructor with essential fields
    public Notification(User user, String title, String message, String type) {
        this();
        this.user = user;
        this.title = title;
        this.message = message;
        this.type = type;
        this.priority = "MEDIUM";
    }
    
    // Getters and Setters
    public Long getNotificationId() { return notificationId; }
    public void setNotificationId(Long notificationId) { this.notificationId = notificationId; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    
    public LocalDateTime getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
    
    public LocalDateTime getReadDate() { return readDate; }
    public void setReadDate(LocalDateTime readDate) { this.readDate = readDate; }
    
    public String getRelatedEntityType() { return relatedEntityType; }
    public void setRelatedEntityType(String relatedEntityType) { this.relatedEntityType = relatedEntityType; }
    
    public Long getRelatedEntityId() { return relatedEntityId; }
    public void setRelatedEntityId(Long relatedEntityId) { this.relatedEntityId = relatedEntityId; }
}

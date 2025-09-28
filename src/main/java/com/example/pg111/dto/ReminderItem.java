package com.example.pg111.dto;

import java.time.LocalDate;

public class ReminderItem {
    private String type;      // leave, review
    private String title;     // e.g., "Approved Leave Starts Soon"
    private String description;
    private LocalDate dueDate;
    private String severity;  // urgent, warning, info

    public ReminderItem() {}

    public ReminderItem(String type, String title, String description, LocalDate dueDate, String severity) {
        this.type = type;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.severity = severity;
    }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
}

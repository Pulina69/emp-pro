package com.example.emppro.model;

public class DashboardStats {
    public long totalEmployees;
    public long activeEmployees;
    public long pendingLeaveRequests;
    public long todayAttendance;
    
    public DashboardStats() {}
    
    // Getters and Setters
    public long getTotalEmployees() { return totalEmployees; }
    public void setTotalEmployees(long totalEmployees) { this.totalEmployees = totalEmployees; }
    
    public long getActiveEmployees() { return activeEmployees; }
    public void setActiveEmployees(long activeEmployees) { this.activeEmployees = activeEmployees; }
    
    public long getPendingLeaveRequests() { return pendingLeaveRequests; }
    public void setPendingLeaveRequests(long pendingLeaveRequests) { this.pendingLeaveRequests = pendingLeaveRequests; }
    
    public long getTodayAttendance() { return todayAttendance; }
    public void setTodayAttendance(long todayAttendance) { this.todayAttendance = todayAttendance; }
}

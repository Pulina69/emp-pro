package com.example.pg111.dto;

public class EmployeeDashboardDto {
    private int annualLeaveBalance;
    private int sickLeaveTaken;
    private double lastNetSalary;
    private double lastReviewRating;
    private String upcomingLeave;
    private String reminders;

    public int getAnnualLeaveBalance() { return annualLeaveBalance; }
    public void setAnnualLeaveBalance(int annualLeaveBalance) { this.annualLeaveBalance = annualLeaveBalance; }

    public int getSickLeaveTaken() { return sickLeaveTaken; }
    public void setSickLeaveTaken(int sickLeaveTaken) { this.sickLeaveTaken = sickLeaveTaken; }

    public double getLastNetSalary() { return lastNetSalary; }
    public void setLastNetSalary(double lastNetSalary) { this.lastNetSalary = lastNetSalary; }

    public double getLastReviewRating() { return lastReviewRating; }
    public void setLastReviewRating(double lastReviewRating) { this.lastReviewRating = lastReviewRating; }

    public String getUpcomingLeave() { return upcomingLeave; }
    public void setUpcomingLeave(String upcomingLeave) { this.upcomingLeave = upcomingLeave; }

    public String getReminders() { return reminders; }
    public void setReminders(String reminders) { this.reminders = reminders; }
}

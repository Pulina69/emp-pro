package com.example.pg111.dto;

import com.example.pg111.model.LeaveRequest;
import java.time.LocalDate;

public class LeaveRequestDto {
    private Integer id;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public LeaveRequestDto() {}

    public LeaveRequestDto(Integer id, String leaveType, LocalDate startDate, LocalDate endDate, String status) {
        this.id = id;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public static LeaveRequestDto fromEntity(LeaveRequest lr) {
        return new LeaveRequestDto(
                lr.getId(),
                lr.getLeaveType() != null ? lr.getLeaveType().getName() : null,
                lr.getStartDate(),
                lr.getEndDate(),
                lr.getStatus()
        );
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

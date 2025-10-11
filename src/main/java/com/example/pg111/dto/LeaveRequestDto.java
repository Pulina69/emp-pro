package com.example.pg111.dto;

import com.example.pg111.model.LeaveRequest;
import java.time.LocalDate;

public class LeaveRequestDto {
    private Integer leaveRequestId;
    private String leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private String reason;


    public LeaveRequestDto() {}

    public LeaveRequestDto(Integer leaveRequestId, String leaveType, LocalDate startDate, LocalDate endDate, String status, String reason) {
        this.leaveRequestId = leaveRequestId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.reason = reason;
    }


    public static LeaveRequestDto fromEntity(LeaveRequest lr) {
    return new LeaveRequestDto(
        lr.getId(),
        lr.getLeaveType() != null ? lr.getLeaveType().getName() : null,
        lr.getStartDate(),
        lr.getEndDate(),
        lr.getStatus(),
        lr.getReason()
    );
    }

    public Integer getLeaveRequestId() { return leaveRequestId; }
    public void setLeaveRequestId(Integer leaveRequestId) { this.leaveRequestId = leaveRequestId; }
    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}

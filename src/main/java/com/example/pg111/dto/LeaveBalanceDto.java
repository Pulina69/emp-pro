package com.example.pg111.dto;

public class LeaveBalanceDto {
    private String leaveTypeName;
    private Integer allocatedDays;
    private Integer usedDays;

    public LeaveBalanceDto() {}

    public LeaveBalanceDto(String leaveTypeName, Integer allocatedDays, Integer usedDays) {
        this.leaveTypeName = leaveTypeName;
        this.allocatedDays = allocatedDays;
        this.usedDays = usedDays;
    }

    public String getLeaveTypeName() { return leaveTypeName; }
    public void setLeaveTypeName(String leaveTypeName) { this.leaveTypeName = leaveTypeName; }
    public Integer getAllocatedDays() { return allocatedDays; }
    public void setAllocatedDays(Integer allocatedDays) { this.allocatedDays = allocatedDays; }
    public Integer getUsedDays() { return usedDays; }
    public void setUsedDays(Integer usedDays) { this.usedDays = usedDays; }
}

package com.example.pg111.dto;

public class FinanceMetricsDto {
    private double totalPayroll;
    private long payslipsGenerated;
    private long pendingCalculations;

    public FinanceMetricsDto() {}

    public FinanceMetricsDto(double totalPayroll, long payslipsGenerated, long pendingCalculations) {
        this.totalPayroll = totalPayroll;
        this.payslipsGenerated = payslipsGenerated;
        this.pendingCalculations = pendingCalculations;
    }

    public double getTotalPayroll() { return totalPayroll; }
    public void setTotalPayroll(double totalPayroll) { this.totalPayroll = totalPayroll; }
    public long getPayslipsGenerated() { return payslipsGenerated; }
    public void setPayslipsGenerated(long payslipsGenerated) { this.payslipsGenerated = payslipsGenerated; }
    public long getPendingCalculations() { return pendingCalculations; }
    public void setPendingCalculations(long pendingCalculations) { this.pendingCalculations = pendingCalculations; }
}

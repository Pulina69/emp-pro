package com.example.emppro.service;

import com.example.emppro.model.LeaveRequest;
import com.example.emppro.model.LeaveStatus;
import com.example.emppro.repository.LeaveRequestRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LeaveService {
    
    private final LeaveRequestRepository leaveRequestRepository;
    
    public LeaveService(LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }
    
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }
    
    public List<LeaveRequest> getLeaveRequestsByEmployeeId(String employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }
    
    public List<LeaveRequest> getPendingLeaveRequests() {
        return leaveRequestRepository.findByStatus(LeaveStatus.PENDING);
    }
    
    public LeaveRequest saveLeaveRequest(LeaveRequest leaveRequest) {
        return leaveRequestRepository.save(leaveRequest);
    }
    
    public LeaveRequest getLeaveRequestById(Long id) {
        return leaveRequestRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Leave request not found with id: " + id));
    }
    
    public LeaveRequest approveLeaveRequest(Long id, String comments) {
        Optional<LeaveRequest> optionalLeave = leaveRequestRepository.findById(id);
        if (optionalLeave.isPresent()) {
            LeaveRequest leaveRequest = optionalLeave.get();
            leaveRequest.setStatus(LeaveStatus.APPROVED);
            leaveRequest.setApproverComments(comments);
            leaveRequest.setApprovalDate(LocalDateTime.now());
            return leaveRequestRepository.save(leaveRequest);
        }
        throw new RuntimeException("Leave request not found");
    }
    
    public LeaveRequest rejectLeaveRequest(Long id, String comments) {
        Optional<LeaveRequest> optionalLeave = leaveRequestRepository.findById(id);
        if (optionalLeave.isPresent()) {
            LeaveRequest leaveRequest = optionalLeave.get();
            leaveRequest.setStatus(LeaveStatus.REJECTED);
            leaveRequest.setApproverComments(comments);
            leaveRequest.setApprovalDate(LocalDateTime.now());
            return leaveRequestRepository.save(leaveRequest);
        }
        throw new RuntimeException("Leave request not found");
    }
    
    public long getTotalLeaveDays(String employeeId, int year) {
        List<LeaveRequest> approvedLeaves = leaveRequestRepository.findByEmployeeIdAndStatus(employeeId, LeaveStatus.APPROVED);
        return approvedLeaves.stream()
            .filter(leave -> leave.getStartDate().getYear() == year)
            .mapToLong(leave -> leave.getDaysRequested())
            .sum();
    }
}

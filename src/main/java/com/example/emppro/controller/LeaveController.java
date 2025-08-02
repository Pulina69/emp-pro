package com.example.emppro.controller;

import com.example.emppro.model.LeaveRequest;
import com.example.emppro.service.LeaveService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-requests")
@CrossOrigin(origins = "*")
public class LeaveController {
    
    private final LeaveService leaveService;
    
    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }
    
    @GetMapping
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveService.getAllLeaveRequests();
    }
    
    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> getLeaveRequestsByEmployeeId(@PathVariable String employeeId) {
        return leaveService.getLeaveRequestsByEmployeeId(employeeId);
    }
    
    @GetMapping("/pending")
    public List<LeaveRequest> getPendingLeaveRequests() {
        return leaveService.getPendingLeaveRequests();
    }
    
    @PostMapping
    public LeaveRequest createLeaveRequest(@RequestBody LeaveRequest leaveRequest) {
        return leaveService.saveLeaveRequest(leaveRequest);
    }
    
    @PostMapping("/{id}/approve")
    public LeaveRequest approveLeaveRequest(@PathVariable Long id, @RequestBody(required = false) String comments) {
        return leaveService.approveLeaveRequest(id, comments != null ? comments : "");
    }
    
    @PostMapping("/{id}/reject")
    public LeaveRequest rejectLeaveRequest(@PathVariable Long id, @RequestBody(required = false) String comments) {
        return leaveService.rejectLeaveRequest(id, comments != null ? comments : "");
    }
    
    @GetMapping("/employee/{employeeId}/total-days/{year}")
    public long getTotalLeaveDays(@PathVariable String employeeId, @PathVariable int year) {
        return leaveService.getTotalLeaveDays(employeeId, year);
    }
}

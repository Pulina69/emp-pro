package com.example.pg111.controller;

import com.example.pg111.model.LeaveRequest;
import com.example.pg111.service.LeaveRequestService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {
    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestService.getAllLeaveRequests();
    }

    @PostMapping
    public LeaveRequest submitLeaveRequest(@RequestBody LeaveRequest leaveRequest) {
        return leaveRequestService.submitLeaveRequest(leaveRequest);
    }

    @PostMapping("/approve")
    public LeaveRequest approveLeave(@RequestParam Integer id) {
        return leaveRequestService.approveLeave(id);
    }

    @PostMapping("/reject")
    public LeaveRequest rejectLeave(@RequestParam Integer id) {
        return leaveRequestService.rejectLeave(id);
    }
}

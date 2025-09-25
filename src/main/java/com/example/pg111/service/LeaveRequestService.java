package com.example.pg111.service;

import com.example.pg111.model.LeaveRequest;
import com.example.pg111.repository.LeaveRequestRepository;
import com.example.pg111.service.SystemLogService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveRequestService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final SystemLogService systemLogService;

    public LeaveRequestService(LeaveRequestRepository leaveRequestRepository, SystemLogService systemLogService) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.systemLogService = systemLogService;
    }

    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }

    public LeaveRequest submitLeaveRequest(LeaveRequest leaveRequest) {
        return leaveRequestRepository.save(leaveRequest);
    }

    public LeaveRequest approveLeave(Integer id) {
        LeaveRequest req = leaveRequestRepository.findById(id).orElse(null);
        if (req != null) {
            req.setStatus("Approved");
            LeaveRequest saved = leaveRequestRepository.save(req);
            systemLogService.logLeaveApproval("system", id);
            return saved;
        }
        return null;
    }

    public LeaveRequest rejectLeave(Integer id) {
        LeaveRequest req = leaveRequestRepository.findById(id).orElse(null);
        if (req != null) {
            req.setStatus("Rejected");
            LeaveRequest saved = leaveRequestRepository.save(req);
            // Could log rejection similarly if desired
            return saved;
        }
        return null;
    }
}

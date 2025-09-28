package com.example.pg111.controller;

import com.example.pg111.dto.LeaveRequestDto;
import com.example.pg111.dto.LeaveRequestCreateDto;
import com.example.pg111.model.Employee;
import com.example.pg111.model.LeaveRequest;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import com.example.pg111.repository.LeaveTypeRepository;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.service.LeaveRequestService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {
    private final LeaveRequestService leaveRequestService;
    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveTypeRepository leaveTypeRepository;
    private final UserRepository userRepository;

    public LeaveRequestController(LeaveRequestService leaveRequestService,
                                  LeaveRequestRepository leaveRequestRepository,
                                  EmployeeRepository employeeRepository,
                                  LeaveTypeRepository leaveTypeRepository,
                                  UserRepository userRepository) {
        this.leaveRequestService = leaveRequestService;
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
        this.leaveTypeRepository = leaveTypeRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestService.getAllLeaveRequests();
    }

    // Logged-in employee's leave requests (optionally filter by status)
    @GetMapping("/me")
    public List<LeaveRequestDto> myLeaves(HttpSession session, HttpServletRequest request,
                                          @RequestParam(value = "status", required = false) String status) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return List.of();
        Optional<Employee> emp = employeeRepository.findById(employeeId);
        if (emp.isEmpty()) return List.of();
        List<LeaveRequest> all = leaveRequestRepository.findByEmployee(emp.get());
        return all.stream()
                .filter(lr -> status == null || (lr.getStatus()!=null && lr.getStatus().equalsIgnoreCase(status)))
                .map(LeaveRequestDto::fromEntity)
                .collect(Collectors.toList());
    }

    @PostMapping
    public LeaveRequest submitLeaveRequest(@RequestBody LeaveRequest leaveRequest) {
        return leaveRequestService.submitLeaveRequest(leaveRequest);
    }

    // Create a leave request for current employee
    @PostMapping("/me")
    public ResponseEntity<?> createMyLeave(HttpSession session, HttpServletRequest request,
                                         @RequestBody LeaveRequestCreateDto payload) {
        String employeeId = resolveEmployeeId(session, request);
    if (employeeId == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
        .header("Content-Type", "text/plain")
        .body("Not logged in. Unable to resolve employee.");
        Optional<Employee> emp = employeeRepository.findById(employeeId);
    if (emp.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .header("Content-Type", "text/plain")
        .body("Employee not found: " + employeeId);

        // Basic payload validation
        if ((payload.getLeaveTypeId() == null || payload.getLeaveTypeId() <= 0)
                && (payload.getLeaveTypeName() == null || payload.getLeaveTypeName().isBlank())) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .header("Content-Type", "text/plain")
            .body("leaveTypeId or leaveTypeName is required");
        }
        if (payload.getStartDate() == null || payload.getEndDate() == null) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .header("Content-Type", "text/plain")
            .body("startDate and endDate are required");
        }
        if (payload.getEndDate().isBefore(payload.getStartDate())) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .header("Content-Type", "text/plain")
            .body("endDate must be on or after startDate");
        }

        LeaveRequest lr = new LeaveRequest();
        lr.setEmployee(emp.get());
        if (payload.getLeaveTypeId() != null) {
            leaveTypeRepository.findById(payload.getLeaveTypeId()).ifPresent(lr::setLeaveType);
        } else if (payload.getLeaveTypeName() != null && !payload.getLeaveTypeName().isBlank()) {
            String typed = payload.getLeaveTypeName().trim();
            // try find by name
            var existing = leaveTypeRepository.findByNameIgnoreCase(typed);
            if (existing.isPresent()) {
                lr.setLeaveType(existing.get());
            } else {
                // create a new leave type with this name
                com.example.pg111.model.LeaveType nt = new com.example.pg111.model.LeaveType();
                nt.setName(typed);
                nt.setDescription("Created via request");
                nt = leaveTypeRepository.save(nt);
                lr.setLeaveType(nt);
            }
        }
        // Assign dates
        lr.setStartDate(payload.getStartDate());
        lr.setEndDate(payload.getEndDate());
        lr.setStatus("Pending");

        // If leave type still not resolved, return 400
    if (lr.getLeaveType() == null) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .header("Content-Type", "text/plain")
            .body("Invalid leave type");
    }

        try {
            LeaveRequest saved = leaveRequestService.submitLeaveRequest(lr);
            return ResponseEntity.ok(LeaveRequestDto.fromEntity(saved));
    } catch (Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .header("Content-Type", "text/plain")
            .body("Server error: " + ex.getMessage());
        }
    }

    @PostMapping("/approve")
    public LeaveRequest approveLeave(@RequestParam Integer id) {
        return leaveRequestService.approveLeave(id);
    }

    @PostMapping("/reject")
    public LeaveRequest rejectLeave(@RequestParam Integer id) {
        return leaveRequestService.rejectLeave(id);
    }

    private String resolveEmployeeId(HttpSession session, HttpServletRequest request) {
        Object sid = session.getAttribute("employeeId");
        if (sid != null) return String.valueOf(sid);
        Object uname = session.getAttribute("username");
        if (uname != null) {
            var u = userRepository.findById(String.valueOf(uname));
            if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
        }
        if (request.getCookies()!=null) {
            for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
            for (var c: request.getCookies()) if ("username".equals(c.getName())) {
                String cookieUsername = c.getValue();
                var u = userRepository.findById(cookieUsername);
                if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
            }
        }
        return null;
    }
}

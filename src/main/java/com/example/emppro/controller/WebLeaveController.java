package com.example.emppro.controller;

import com.example.emppro.model.LeaveRequest;
import com.example.emppro.model.LeaveType;
import com.example.emppro.model.LeaveStatus;
import com.example.emppro.service.LeaveService;
import com.example.emppro.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/web")
public class WebLeaveController {
    
    private final LeaveService leaveService;
    private final EmployeeService employeeService;
    
    public WebLeaveController(LeaveService leaveService, EmployeeService employeeService) {
        this.leaveService = leaveService;
        this.employeeService = employeeService;
    }
    
    @GetMapping("/leave-requests")
    public String listLeaveRequests(Model model) {
        List<LeaveRequest> leaveRequests = leaveService.getAllLeaveRequests();
        model.addAttribute("leaveRequests", leaveRequests);
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "leave-list";
    }
    
    @GetMapping("/leave-requests/add")
    public String showAddLeaveForm(Model model) {
        model.addAttribute("leaveRequest", new LeaveRequest());
        model.addAttribute("employees", employeeService.getAllEmployees());
        model.addAttribute("leaveTypes", LeaveType.values());
        return "add-leave";
    }
    
    @PostMapping("/leave-requests/add")
    public String addLeaveRequest(@ModelAttribute LeaveRequest leaveRequest, 
                                 RedirectAttributes redirectAttributes) {
        try {
            leaveService.saveLeaveRequest(leaveRequest);
            redirectAttributes.addFlashAttribute("success", "Leave request submitted successfully!");
            return "redirect:/web/leave-requests";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error submitting leave request: " + e.getMessage());
            return "redirect:/web/leave-requests/add";
        }
    }
    
    @PostMapping("/leave-requests/{id}/approve")
    public String approveLeaveRequest(@PathVariable Long id, 
                                     @RequestParam(required = false) String comments,
                                     RedirectAttributes redirectAttributes) {
        try {
            leaveService.approveLeaveRequest(id, comments != null ? comments : "");
            redirectAttributes.addFlashAttribute("success", "Leave request approved!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error approving leave request: " + e.getMessage());
        }
        return "redirect:/web/leave-requests";
    }
    
    @PostMapping("/leave-requests/{id}/reject")
    public String rejectLeaveRequest(@PathVariable Long id, 
                                    @RequestParam(required = false) String comments,
                                    RedirectAttributes redirectAttributes) {
        try {
            leaveService.rejectLeaveRequest(id, comments != null ? comments : "");
            redirectAttributes.addFlashAttribute("success", "Leave request rejected!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error rejecting leave request: " + e.getMessage());
        }
        return "redirect:/web/leave-requests";
    }
}

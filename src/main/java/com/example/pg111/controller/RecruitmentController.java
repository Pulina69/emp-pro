package com.example.pg111.controller;

import com.example.pg111.service.PermissionService;
import com.example.pg111.security.RolePermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recruitment")
public class RecruitmentController {
    
    @Autowired
    private PermissionService permissionService;
    
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessRecruitmentModule(authentication.principal)")
    public String recruitmentPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "recruitment/recruitment";
    }
    
    @GetMapping("/job-posting")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.RECRUITMENT_POST_JOBS + "')")
    public String jobPostingPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "recruitment/job-posting";
    }
    
    @GetMapping("/application-tracking")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.RECRUITMENT_MANAGE_APPLICATIONS + "')")
    public String applicationTrackingPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "recruitment/application-tracking";
    }
    
    @GetMapping("/interview-scheduling")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.RECRUITMENT_SCHEDULE_INTERVIEWS + "')")
    public String interviewSchedulingPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "recruitment/interview-scheduling";
    }
    
    @GetMapping("/onboarding-checklist")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.RECRUITMENT_ONBOARD + "')")
    public String onboardingChecklistPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "recruitment/onboarding-checklist";
    }
}

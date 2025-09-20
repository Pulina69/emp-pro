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
@RequestMapping("/performance")
public class PerformanceController {
    
    @Autowired
    private PermissionService permissionService;
    
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessPerformanceModule(authentication.principal)")
    public String performancePage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "performance/performance";
    }
    
    @GetMapping("/kpi-tracking")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PERFORMANCE_VIEW + "')")
    public String kpiTrackingPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "performance/kpi-tracking";
    }
    
    @GetMapping("/performance-reviews")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.PERFORMANCE_REVIEW + "')")
    public String performanceReviewsPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "performance/performance-reviews";
    }
}

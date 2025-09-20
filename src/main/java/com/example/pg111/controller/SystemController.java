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
@RequestMapping("/system")
public class SystemController {
    
    @Autowired
    private PermissionService permissionService;
    
    @GetMapping("")
    @PreAuthorize("@permissionService.canAccessSystemModule(authentication.principal)")
    public String systemPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "system/system";
    }
    
    @GetMapping("/user-management")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.USER_MANAGEMENT + "')")
    public String userManagementPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "system/user-management";
    }
    
    @GetMapping("/data-backup")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.SYSTEM_BACKUP + "')")
    public String dataBackupPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "system/data-backup";
    }
    
    @GetMapping("/system-analytics")
    @PreAuthorize("@permissionService.hasPermission(authentication.principal, '" + RolePermissions.SYSTEM_ANALYTICS + "')")
    public String systemAnalyticsPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        model.addAttribute("username", auth.getName());
        return "system/system-analytics";
    }
}

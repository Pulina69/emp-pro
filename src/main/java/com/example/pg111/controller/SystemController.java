package com.example.pg111.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/system")
public class SystemController {
    
    @GetMapping("")
    public String systemPage(Model model) {
        return "system/system";
    }
    
    @GetMapping("/user-management")
    public String userManagementPage() {
        return "system/user-management";
    }
    
    @GetMapping("/data-backup")
    public String dataBackupPage() {
        return "system/data-backup";
    }
    
    @GetMapping("/system-analytics")
    public String systemAnalyticsPage() {
        return "system/system-analytics";
    }
}

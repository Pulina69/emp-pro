package com.example.pg111.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/performance")
public class PerformanceController {
    
    @GetMapping("")
    public String performancePage(Model model) {
        return "performance/performance";
    }
    
    @GetMapping("/kpi-tracking")
    public String kpiTrackingPage() {
        return "performance/kpi-tracking";
    }
    
    @GetMapping("/performance-reviews")
    public String performanceReviewsPage() {
        return "performance/performance-reviews";
    }
}

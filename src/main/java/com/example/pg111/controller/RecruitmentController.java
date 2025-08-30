package com.example.pg111.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recruitment")
public class RecruitmentController {
    
    @GetMapping("")
    public String recruitmentPage(Model model) {
        return "recruitment/recruitment";
    }
    
    @GetMapping("/job-posting")
    public String jobPostingPage() {
        return "recruitment/job-posting";
    }
    
    @GetMapping("/application-tracking")
    public String applicationTrackingPage() {
        return "recruitment/application-tracking";
    }
    
    @GetMapping("/interview-scheduling")
    public String interviewSchedulingPage() {
        return "recruitment/interview-scheduling";
    }
    
    @GetMapping("/onboarding-checklist")
    public String onboardingChecklistPage() {
        return "recruitment/onboarding-checklist";
    }
}

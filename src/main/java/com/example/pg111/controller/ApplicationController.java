package com.example.pg111.controller;

import com.example.pg111.model.Application;
import com.example.pg111.service.ApplicationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @PostMapping
    public Application addApplication(@RequestBody Application application) {
        return applicationService.addApplication(application);
    }

    @DeleteMapping("/{id}")
    public void deleteApplication(@PathVariable Integer id) {
        applicationService.deleteApplication(id);
    }

    // Shortlist application endpoint
    @PostMapping("/{id}/shortlist")
    public void shortlist(@PathVariable Integer id) {
        applicationService.shortlist(id);
    }

    // Reject application endpoint
    @PostMapping("/{id}/reject")
    public void reject(@PathVariable Integer id) {
        applicationService.reject(id);
    }
}

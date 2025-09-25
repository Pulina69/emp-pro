package com.example.pg111.controller;

import com.example.pg111.model.Job;
import com.example.pg111.service.JobService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }

    // Close job endpoint
    @PostMapping("/{id}/close")
    public void closeJob(@PathVariable String id) {
        jobService.closeJob(id);
    }
}

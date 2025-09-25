package com.example.pg111.controller;

import com.example.pg111.model.Interview;
import com.example.pg111.service.InterviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {
    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @PostMapping
    public Interview addInterview(@RequestBody Interview interview) {
        return interviewService.addInterview(interview);
    }

    // Schedule interview (from applicationId and interviewDate)
    @PostMapping("/schedule")
    public Interview scheduleInterview(@RequestBody ScheduleInterviewRequest req) {
        return interviewService.scheduleInterview(req.getApplicationId(), req.getInterviewDate());
    }

    // Reschedule interview
    @PostMapping("/{id}/reschedule")
    public void reschedule(@PathVariable Integer id, @RequestBody RescheduleInterviewRequest req) {
        interviewService.rescheduleInterview(id, req.getInterviewDate());
    }

    // Update interview result
    @PostMapping("/{id}/result")
    public void updateResult(@PathVariable Integer id, @RequestBody UpdateResultRequest req) {
        interviewService.updateResult(id, req.getResult());
    }

    // DTOs for requests
    public static class ScheduleInterviewRequest {
        private Integer applicationId;
        private java.time.LocalDateTime interviewDate;
        public Integer getApplicationId() { return applicationId; }
        public void setApplicationId(Integer applicationId) { this.applicationId = applicationId; }
        public java.time.LocalDateTime getInterviewDate() { return interviewDate; }
        public void setInterviewDate(java.time.LocalDateTime interviewDate) { this.interviewDate = interviewDate; }
    }
    public static class RescheduleInterviewRequest {
        private java.time.LocalDateTime interviewDate;
        public java.time.LocalDateTime getInterviewDate() { return interviewDate; }
        public void setInterviewDate(java.time.LocalDateTime interviewDate) { this.interviewDate = interviewDate; }
    }
    public static class UpdateResultRequest {
        private String result;
        public String getResult() { return result; }
        public void setResult(String result) { this.result = result; }
    }
}

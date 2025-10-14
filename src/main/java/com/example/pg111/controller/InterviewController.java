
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

    @PutMapping("/{id}")
    public Interview updateInterview(@PathVariable Integer id, @RequestBody Interview updated) {
        updated.setId(id);
        return interviewService.updateInterview(updated);
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @PostMapping
    public Interview addInterview(@RequestBody Interview interview) {
        return interviewService.addInterview(interview);
    }

    @PostMapping("/schedule")
    public Interview scheduleInterview(@RequestBody ScheduleInterviewRequest req) {
        return interviewService.scheduleInterview(req.getApplicationId(), req.getInterviewDate(), req.getInterviewerId());
    }

    @PostMapping("/{id}/reschedule")
    public void reschedule(@PathVariable Integer id, @RequestBody RescheduleInterviewRequest req) {
        interviewService.rescheduleInterview(id, req.getInterviewDate());
    }

    @PostMapping("/{id}/result")
    public void updateResult(@PathVariable Integer id, @RequestBody UpdateResultRequest req) {
        interviewService.updateResult(id, req.getResult());
    }

    public static class ScheduleInterviewRequest {
        private Integer applicationId;
        private java.time.LocalDateTime interviewDate;
        private String interviewerId;
        public Integer getApplicationId() { return applicationId; }
        public void setApplicationId(Integer applicationId) { this.applicationId = applicationId; }
        public java.time.LocalDateTime getInterviewDate() { return interviewDate; }
        public void setInterviewDate(java.time.LocalDateTime interviewDate) { this.interviewDate = interviewDate; }
        public String getInterviewerId() { return interviewerId; }
        public void setInterviewerId(String interviewerId) { this.interviewerId = interviewerId; }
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

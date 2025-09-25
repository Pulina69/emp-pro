package com.example.pg111.service;

import com.example.pg111.model.Interview;
import com.example.pg111.repository.InterviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InterviewService {
    private final InterviewRepository interviewRepository;

    public InterviewService(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview addInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    public Interview scheduleInterview(Integer applicationId, java.time.LocalDateTime interviewDate) {
        Interview interview = new Interview();
        com.example.pg111.model.Application app = new com.example.pg111.model.Application();
        app.setId(applicationId);
        interview.setApplication(app);
        interview.setInterviewDate(interviewDate);
        return interviewRepository.save(interview);
    }

    public void rescheduleInterview(Integer id, java.time.LocalDateTime interviewDate) {
        Interview interview = interviewRepository.findById(id).orElseThrow();
        interview.setInterviewDate(interviewDate);
        interviewRepository.save(interview);
    }

    public void updateResult(Integer id, String result) {
        Interview interview = interviewRepository.findById(id).orElseThrow();
        interview.setFeedback(result);
        interviewRepository.save(interview);
    }
}

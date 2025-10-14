
package com.example.pg111.service;

import com.example.pg111.model.Interview;
import com.example.pg111.repository.InterviewRepository;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class InterviewService {
    private static final Logger logger = LoggerFactory.getLogger(InterviewService.class);
    private final InterviewRepository interviewRepository;
    private final EmployeeRepository employeeRepository;

    public InterviewService(InterviewRepository interviewRepository, EmployeeRepository employeeRepository) {
        this.interviewRepository = interviewRepository;
        this.employeeRepository = employeeRepository;
    }

    public Interview updateInterview(Interview updated) {
        Interview interview = interviewRepository.findById(updated.getId()).orElseThrow();
        interview.setInterviewDate(updated.getInterviewDate());
        interview.setType(updated.getType());
        interview.setFeedback(updated.getFeedback());
        interview.setRating(updated.getRating());
        interview.setApplication(updated.getApplication());
        interview.setInterviewer(updated.getInterviewer());
        return interviewRepository.save(interview);
    }

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview addInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    public Interview scheduleInterview(Integer applicationId, java.time.LocalDateTime interviewDate, String interviewerId) {
        logger.info("Scheduling interview: applicationId={}, interviewDate={}, interviewerId={}", applicationId, interviewDate, interviewerId);
        Interview interview = new Interview();
        com.example.pg111.model.Application app = null;
        try {
            app = new com.example.pg111.model.Application();
            app.setId(applicationId);
            interview.setApplication(app);
        } catch (Exception e) {
            logger.error("Failed to set application: {}", e.getMessage(), e);
            throw new RuntimeException("Invalid applicationId: " + applicationId);
        }
        interview.setInterviewDate(interviewDate);
        if (interviewerId != null && !interviewerId.isEmpty()) {
            try {
                Employee interviewer = employeeRepository.findById(interviewerId).orElse(null);
                if (interviewer == null) {
                    logger.error("No employee found for interviewerId: {}", interviewerId);
                    throw new RuntimeException("Invalid interviewerId: " + interviewerId);
                }
                interview.setInterviewer(interviewer);
            } catch (Exception e) {
                logger.error("Failed to set interviewer: {}", e.getMessage(), e);
                throw new RuntimeException("Invalid interviewerId: " + interviewerId);
            }
        }
        try {
            Interview saved = interviewRepository.save(interview);
            logger.info("Interview scheduled successfully: id={}", saved.getId());
            return saved;
        } catch (Exception e) {
            logger.error("Failed to save interview: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to save interview: " + e.getMessage());
        }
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

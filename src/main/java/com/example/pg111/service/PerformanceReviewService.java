package com.example.pg111.service;

import com.example.pg111.model.PerformanceReview;
import com.example.pg111.model.Employee;
import com.example.pg111.repository.PerformanceReviewRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PerformanceReviewService {
    private final PerformanceReviewRepository performanceReviewRepository;

    public PerformanceReviewService(PerformanceReviewRepository performanceReviewRepository) {
        this.performanceReviewRepository = performanceReviewRepository;
    }

    public List<PerformanceReview> getAllReviews() {
        return performanceReviewRepository.findAll();
    }

    public PerformanceReview addReview(PerformanceReview review) {
        return performanceReviewRepository.save(review);
    }

    public List<PerformanceReview> getReviewsByEmployee(Employee employee) {
        return performanceReviewRepository.findByEmployee(employee);
    }
}

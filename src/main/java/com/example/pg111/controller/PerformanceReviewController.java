package com.example.pg111.controller;

import com.example.pg111.model.PerformanceReview;
import com.example.pg111.service.PerformanceReviewService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/performance-reviews")
public class PerformanceReviewController {
    private final PerformanceReviewService performanceReviewService;

    public PerformanceReviewController(PerformanceReviewService performanceReviewService) {
        this.performanceReviewService = performanceReviewService;
    }

    @GetMapping
    public List<PerformanceReview> getAllReviews() {
        return performanceReviewService.getAllReviews();
    }

    @PostMapping
    public PerformanceReview addReview(@RequestBody PerformanceReview review) {
        return performanceReviewService.addReview(review);
    }
}

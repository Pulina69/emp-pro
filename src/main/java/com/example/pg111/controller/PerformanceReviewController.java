package com.example.pg111.controller;

import com.example.pg111.model.Employee;
import com.example.pg111.model.PerformanceReview;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.service.PerformanceReviewService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/performance-reviews")
public class PerformanceReviewController {
    private final PerformanceReviewService performanceReviewService;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public PerformanceReviewController(PerformanceReviewService performanceReviewService,
                                       EmployeeRepository employeeRepository,
                                       UserRepository userRepository) {
        this.performanceReviewService = performanceReviewService;
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<PerformanceReview> getAllReviews() {
        return performanceReviewService.getAllReviews();
    }

    // Reviews for the current logged-in employee
    @GetMapping("/me")
    public List<PerformanceReview> myReviews(HttpSession session, HttpServletRequest request) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return new ArrayList<>();
        Optional<Employee> emp = employeeRepository.findById(employeeId);
        if (emp.isEmpty()) return new ArrayList<>();
        return performanceReviewService.getReviewsByEmployee(emp.get());
    }

    @PostMapping
    public PerformanceReview addReview(@RequestBody PerformanceReview review) {
        // Attach managed employee and reviewer entities if only IDs are provided
        if (review.getEmployee() != null && review.getEmployee().getId() != null) {
            String empId = review.getEmployee().getId();
            employeeRepository.findById(empId).ifPresent(review::setEmployee);
        }
        if (review.getReviewer() != null && review.getReviewer().getId() != null) {
            String revId = review.getReviewer().getId();
            employeeRepository.findById(revId).ifPresent(review::setReviewer);
        }
        return performanceReviewService.addReview(review);
    }

    @PutMapping("/{id}")
    public PerformanceReview updateReview(@PathVariable Integer id, @RequestBody PerformanceReview patch) {
        PerformanceReview existing = performanceReviewService.getReview(id).orElseThrow();
        // merge only provided fields
        if (patch.getEmployee() != null && patch.getEmployee().getId() != null) {
            employeeRepository.findById(patch.getEmployee().getId()).ifPresent(existing::setEmployee);
        }
        if (patch.getReviewer() != null && patch.getReviewer().getId() != null) {
            employeeRepository.findById(patch.getReviewer().getId()).ifPresent(existing::setReviewer);
        }
        if (patch.getReviewDate() != null) existing.setReviewDate(patch.getReviewDate());
        if (patch.getRating() != null) existing.setRating(patch.getRating());
        if (patch.getComments() != null) existing.setComments(patch.getComments());
        if (patch.getGoals() != null) existing.setGoals(patch.getGoals());
        return performanceReviewService.addReview(existing);
    }

    private String resolveEmployeeId(HttpSession session, HttpServletRequest request) {
        Object sid = session.getAttribute("employeeId");
        if (sid != null) return String.valueOf(sid);
        Object uname = session.getAttribute("username");
        if (uname != null) {
            var u = userRepository.findById(String.valueOf(uname));
            if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
        }
        if (request.getCookies()!=null) {
            for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
            for (var c: request.getCookies()) if ("username".equals(c.getName())) {
                String cookieUsername = c.getValue();
                var u = userRepository.findById(cookieUsername);
                if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
            }
        }
        return null;
    }
}

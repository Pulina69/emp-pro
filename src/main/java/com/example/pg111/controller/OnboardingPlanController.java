package com.example.pg111.controller;


import com.example.pg111.model.OnboardingPlan;
import com.example.pg111.model.Application;
import com.example.pg111.model.Employee;
import com.example.pg111.service.OnboardingPlanService;
import com.example.pg111.repository.ApplicationRepository;
import com.example.pg111.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/onboarding-plans")
public class OnboardingPlanController {
    private final OnboardingPlanService service;
    private final ApplicationRepository applicationRepository;
    private final EmployeeRepository employeeRepository;

    public OnboardingPlanController(OnboardingPlanService service, ApplicationRepository applicationRepository, EmployeeRepository employeeRepository) {
        this.service = service;
        this.applicationRepository = applicationRepository;
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public List<OnboardingPlan> all(){ return service.getAll(); }

    @PostMapping
    public OnboardingPlan create(@RequestBody OnboardingPlan plan, @RequestParam(required = false) Integer candidateId, @RequestParam(required = false) String managerId) {
        // If candidateId is provided, fetch Application and set fields
        if (candidateId != null) {
            applicationRepository.findById(candidateId).ifPresent(app -> {
                plan.setApplication(app);
                plan.setCandidateName(app.getCandidateName());
                plan.setEmail(app.getCandidateEmail());
                plan.setPosition(app.getJob() != null ? app.getJob().getTitle() : plan.getPosition());
            });
        }
        // If managerId is provided, fetch Employee and set manager name
        if (managerId != null) {
            employeeRepository.findById(managerId).ifPresent(emp -> {
                plan.setManager(emp.getFirstName() + " " + emp.getLastName());
            });
        }
        return service.create(plan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){ service.delete(id); }
}

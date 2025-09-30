package com.example.pg111.controller;

import com.example.pg111.model.OnboardingPlan;
import com.example.pg111.service.OnboardingPlanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/onboarding-plans")
public class OnboardingPlanController {
    private final OnboardingPlanService service;

    public OnboardingPlanController(OnboardingPlanService service) { this.service = service; }

    @GetMapping
    public List<OnboardingPlan> all(){ return service.getAll(); }

    @PostMapping
    public OnboardingPlan create(@RequestBody OnboardingPlan plan){ return service.create(plan); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){ service.delete(id); }
}

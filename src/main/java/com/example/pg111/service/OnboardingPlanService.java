package com.example.pg111.service;

import com.example.pg111.model.OnboardingPlan;
import com.example.pg111.repository.OnboardingPlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OnboardingPlanService {
    private final OnboardingPlanRepository repository;

    public OnboardingPlanService(OnboardingPlanRepository repository) {
        this.repository = repository;
    }

    public List<OnboardingPlan> getAll(){ return repository.findAll(); }

    public OnboardingPlan create(OnboardingPlan p){ return repository.save(p); }

    public void delete(Integer id){ repository.deleteById(id); }
}

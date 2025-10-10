package com.example.pg111.repository;

import com.example.pg111.model.OnboardingPlan;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OnboardingPlanRepository extends JpaRepository<OnboardingPlan, Integer> {
}
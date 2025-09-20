package com.example.pg111.repository;

import com.example.pg111.entity.EmployeeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeDetailsRepository extends JpaRepository<EmployeeDetails, Long> {
    
    // Find employee details by email
    Optional<EmployeeDetails> findByEmail(String email);
    
    // Check if email exists
    boolean existsByEmail(String email);
}
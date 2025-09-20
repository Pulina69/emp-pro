package com.example.pg111.repository;

import com.example.pg111.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    // Find role by name
    Optional<Role> findByRoleName(String roleName);
    
    // Find all active roles
    List<Role> findByIsActiveTrue();
    
    // Check if role name exists
    boolean existsByRoleName(String roleName);
}
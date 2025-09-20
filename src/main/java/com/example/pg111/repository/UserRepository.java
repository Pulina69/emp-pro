package com.example.pg111.repository;

import com.example.pg111.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    
    // Find user by username (already the ID)
    Optional<User> findByUsername(String username);
    
    // Find user by username with role eagerly loaded (for authentication)
    @Query("SELECT u FROM User u JOIN FETCH u.role LEFT JOIN FETCH u.employeeDetails WHERE u.username = :username")
    Optional<User> findByUsernameWithRole(String username);
    
    // Find user by email through employee details
    @Query("SELECT u FROM User u WHERE u.employeeDetails.email = :email")
    Optional<User> findByEmail(String email);
    
    // Find all active users
    List<User> findByIsActiveTrue();
    
    // Find users by role
    @Query("SELECT u FROM User u WHERE u.role.roleName = :roleName")
    List<User> findByRoleName(String roleName);
    
    // Count active users
    long countByIsActiveTrue();
    
    // Check if username exists
    boolean existsByUsername(String username);
    
    // Check if email exists through employee details
    @Query("SELECT COUNT(u) > 0 FROM User u WHERE u.employeeDetails.email = :email")
    boolean existsByEmail(String email);
}

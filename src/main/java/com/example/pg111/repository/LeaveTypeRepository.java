package com.example.pg111.repository;

import com.example.pg111.model.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LeaveTypeRepository extends JpaRepository<LeaveType, Integer> {
	Optional<LeaveType> findByNameIgnoreCase(String name);
}

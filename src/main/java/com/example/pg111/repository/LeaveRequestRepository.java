package com.example.pg111.repository;

import com.example.pg111.model.LeaveRequest;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {
	List<LeaveRequest> findByStatus(String status);
	long countByStatusIgnoreCase(String status);

	@Query("SELECT lr.status, COUNT(lr) FROM LeaveRequest lr GROUP BY lr.status")
	List<Object[]> countByStatus();
	
	List<LeaveRequest> findByEmployee(Employee employee);
	void deleteByEmployee(Employee employee);
}

package com.example.pg111.repository;

import com.example.pg111.model.LeaveBalance;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Integer> {
	void deleteByEmployee(Employee employee);

	List<LeaveBalance> findByEmployee(Employee employee);
}

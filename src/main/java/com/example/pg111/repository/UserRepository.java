package com.example.pg111.repository;

import com.example.pg111.model.User;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
	Optional<User> findByUsernameAndPassword(String username, String password);
	Optional<User> findByEmployee(Employee employee);
	void deleteByEmployee(Employee employee);
	long countByStatusIgnoreCase(String status);

	@Modifying
	@Query(value = "DELETE FROM users WHERE employee_id = :employeeId", nativeQuery = true)
	void deleteByEmployeeId(@Param("employeeId") String employeeId);
}

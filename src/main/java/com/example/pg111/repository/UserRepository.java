package com.example.pg111.repository;

import com.example.pg111.model.User;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
	Optional<User> findByUsernameAndPassword(String username, String password);
	Optional<User> findByEmployee(Employee employee);
	long countByStatusIgnoreCase(String status);
}

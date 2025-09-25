package com.example.pg111.repository;

import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
	long countByStartDateBetween(LocalDate start, LocalDate end);
	List<Employee> findTop5ByStartDateAfterOrderByStartDateAsc(LocalDate date);
}

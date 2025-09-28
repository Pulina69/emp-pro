package com.example.pg111.repository;

import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
	long countByStartDateBetween(LocalDate start, LocalDate end);
	List<Employee> findTop5ByStartDateAfterOrderByStartDateAsc(LocalDate date);

	// Department-level distribution (works even without @ManyToOne mapping)
	@Query(value = "SELECT COALESCE(d.department_name,'Unassigned') AS dept, COUNT(*) AS cnt " +
			"FROM employees e LEFT JOIN departments d ON e.department_id = d.department_id " +
			"GROUP BY COALESCE(d.department_name,'Unassigned') ORDER BY dept", nativeQuery = true)
	List<Object[]> countByDepartment();
}

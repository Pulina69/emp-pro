package com.example.pg111.repository;

import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
	long countByStartDateBetween(LocalDate start, LocalDate end);
	List<Employee> findTop5ByStartDateAfterOrderByStartDateAsc(LocalDate date);

	@Query(value = "SELECT COALESCE(d.department_name,'Unassigned') AS dept, COUNT(*) AS cnt " +
			"FROM employees e LEFT JOIN departments d ON e.department_id = d.department_id " +
			"GROUP BY COALESCE(d.department_name,'Unassigned') ORDER BY dept", nativeQuery = true)
	List<Object[]> countByDepartment();
	
	@Modifying
	@Query(value = "UPDATE employees SET manager_id = NULL WHERE manager_id = :managerId", nativeQuery = true)
	void clearManagerReferences(@Param("managerId") String managerId);
}

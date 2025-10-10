package com.example.pg111.repository;

import com.example.pg111.model.Attendance;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
	@Query("SELECT a FROM Attendance a WHERE a.date = :day")
	List<Attendance> findByDate(@Param("day") LocalDate day);
	
	List<Attendance> findByEmployee(Employee employee);
	void deleteByEmployee(Employee employee);

	@Modifying
	@Query(value = "DELETE FROM attendance WHERE employee_id = :employeeId", nativeQuery = true)
	void deleteByEmployeeId(@Param("employeeId") String employeeId);
}

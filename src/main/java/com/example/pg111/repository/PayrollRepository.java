package com.example.pg111.repository;

import com.example.pg111.model.Payroll;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface PayrollRepository extends JpaRepository<Payroll, Integer> {
	List<Payroll> findByEmployee(Employee employee);
	void deleteByEmployee(Employee employee);

    List<Payroll> findByPeriodEndBetween(LocalDate startInclusive, LocalDate endInclusive);
}

package com.example.pg111.repository;

import com.example.pg111.model.Employee;
import com.example.pg111.model.Kpi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KpiRepository extends JpaRepository<Kpi, Integer> {
	List<Kpi> findByEmployee(Employee employee);
	void deleteByEmployee(Employee employee);
	void deleteById(Integer id);
}

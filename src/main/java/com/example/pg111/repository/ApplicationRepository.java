package com.example.pg111.repository;

import com.example.pg111.model.Application;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
		@Query("SELECT a.status, COUNT(a) FROM Application a GROUP BY a.status")
		List<Object[]> countByStatus();
}

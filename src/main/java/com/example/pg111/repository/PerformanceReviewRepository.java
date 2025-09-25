package com.example.pg111.repository;

import com.example.pg111.model.PerformanceReview;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Integer> {

	@Query("SELECT pr.rating FROM PerformanceReview pr")
	List<Double> findAllRatings();
	
	List<PerformanceReview> findByEmployee(Employee employee);
	List<PerformanceReview> findByReviewer(Employee reviewer);
	void deleteByEmployee(Employee employee);
	void deleteByReviewer(Employee reviewer);
}

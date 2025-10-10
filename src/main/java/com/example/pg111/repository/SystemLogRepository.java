package com.example.pg111.repository;

import com.example.pg111.model.SystemLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface SystemLogRepository extends JpaRepository<SystemLog, Integer> {
	java.util.List<SystemLog> findTop10ByOrderByTimestampDesc();
	long countByActionContainingIgnoreCase(String action);
	void deleteByUsername(String username);

	@Transactional
	@Modifying
	@Query("UPDATE SystemLog s SET s.username = :newUsername WHERE s.username = :oldUsername")
	int updateUsername(String oldUsername, String newUsername);
}

package com.example.pg111.repository;

import com.example.pg111.model.SystemLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SystemLogRepository extends JpaRepository<SystemLog, Integer> {
	java.util.List<SystemLog> findTop10ByOrderByTimestampDesc();
	long countByActionContainingIgnoreCase(String action);
}

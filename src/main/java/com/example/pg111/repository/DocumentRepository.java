package com.example.pg111.repository;

import com.example.pg111.model.Document;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository<Document, Integer> {
	void deleteByEmployee(Employee employee);
}

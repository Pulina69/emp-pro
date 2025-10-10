package com.example.pg111.repository;

import com.example.pg111.model.Interview;
import com.example.pg111.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewRepository extends JpaRepository<Interview, Integer> {
	void deleteByInterviewer(Employee interviewer);
}

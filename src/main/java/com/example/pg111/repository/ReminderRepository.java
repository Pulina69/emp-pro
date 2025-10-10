package com.example.pg111.repository;

import com.example.pg111.model.Employee;
import com.example.pg111.model.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReminderRepository extends JpaRepository<Reminder, Integer> {
    List<Reminder> findByEmployee(Employee employee);
    List<Reminder> findByEmployeeAndStatusIgnoreCase(Employee employee, String status);
    List<Reminder> findByEmployeeAndDueDateBetween(Employee employee, LocalDate start, LocalDate end);
    void deleteByEmployee(Employee employee);
}

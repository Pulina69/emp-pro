package com.example.emppro.repository;

import com.example.emppro.model.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    List<Payroll> findByEmployeeId(String employeeId);
    Optional<Payroll> findByEmployeeIdAndMonthAndYear(String employeeId, int month, int year);
    List<Payroll> findByMonthAndYear(int month, int year);
}

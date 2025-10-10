package com.example.pg111.service;

import com.example.pg111.model.Employee;
import com.example.pg111.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class EmployeeService {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
    private final EmployeeRepository employeeRepository;
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    private final AttendanceRepository attendanceRepository;
    private final PayrollRepository payrollRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final ReminderRepository reminderRepository;
    private final KpiRepository kpiRepository;
    private final DocumentRepository documentRepository;
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final UserRepository userRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository,
                          AttendanceRepository attendanceRepository,
                          PayrollRepository payrollRepository,
                          LeaveRequestRepository leaveRequestRepository,
                          PerformanceReviewRepository performanceReviewRepository,
                          ReminderRepository reminderRepository,
                          KpiRepository kpiRepository,
                          DocumentRepository documentRepository,
                          LeaveBalanceRepository leaveBalanceRepository,
                          UserRepository userRepository) {
        this.employeeRepository = employeeRepository;
        this.attendanceRepository = attendanceRepository;
        this.payrollRepository = payrollRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.reminderRepository = reminderRepository;
        this.kpiRepository = kpiRepository;
        this.documentRepository = documentRepository;
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.userRepository = userRepository;
    }

    public List<Employee> getAllEmployees() { return employeeRepository.findAll(); }

    public Optional<Employee> getEmployee(String id) { return employeeRepository.findById(id); }

    public boolean exists(String id) { return employeeRepository.existsById(id); }

    public Employee save(Employee e) { return employeeRepository.save(e); }

    @Transactional
    public void deleteSimple(String id) {
        try {
            logger.info("Simple delete for employee: {}", id);
            
            if (!employeeRepository.existsById(id)) {
                logger.warn("Employee {} not found for deletion", id);
                throw new RuntimeException("Employee not found with ID: " + id);
            }
            
            Employee employee = employeeRepository.findById(id).get();
            
            // Delete foreign key dependencies first to avoid constraint violations
            
            // 1. Delete user accounts (most critical foreign key) - use direct SQL
            logger.info("Deleting user accounts for employee: {}", id);
            try {
                userRepository.deleteByEmployeeId(id);
                logger.info("Successfully deleted user accounts for employee: {}", id);
            } catch (Exception ex) {
                logger.error("Error deleting user accounts for employee {}: {}", id, ex.getMessage());
                // Don't throw here, continue with other deletions
            }
            
            // 2. Clear manager references (employees table self-reference)
            logger.info("Clearing manager references for employee: {}", id);
            try {
                employeeRepository.clearManagerReferences(id);
            } catch (Exception ex) {
                logger.warn("No manager references to clear for employee: {}", id);
            }
            
            // 3. Delete other common dependencies using direct SQL
            try {
                logger.info("Deleting attendance records for employee: {}", id);
                attendanceRepository.deleteByEmployeeId(id);
                logger.info("Successfully deleted attendance records for employee: {}", id);
            } catch (Exception ex) {
                logger.error("Error deleting attendance records for employee {}: {}", id, ex.getMessage());
            }
            
            try {
                logger.info("Deleting leave requests for employee: {}", id);
                leaveRequestRepository.deleteByEmployee(employee);
                logger.info("Successfully deleted leave requests for employee: {}", id);
            } catch (Exception ex) {
                logger.error("Error deleting leave requests for employee {}: {}", id, ex.getMessage());
            }
            
            // Delete from all other possible dependent tables
            try {
                logger.info("Deleting from all other dependent tables for employee: {}", id);
                deleteFromAllDependentTables(id);
            } catch (Exception ex) {
                logger.error("Error deleting from dependent tables for employee {}: {}", id, ex.getMessage());
            }
            
            // 4. Finally delete the employee record
            logger.info("Deleting employee record: {}", id);
            employeeRepository.deleteById(id);
            
            logger.info("Successfully deleted employee: {}", id);
            
        } catch (Exception e) {
            logger.error("Error in simple delete for employee {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Failed to delete employee: " + e.getMessage(), e);
        }
    }

    public Employee createBasicEmployee(String firstName, String lastName, String email, String position, String department, String startDate) {
        try {
            logger.info("Creating basic employee: {} {}, email: {}", firstName, lastName, email);
            
            Employee employee = new Employee();
            employee.setFirstName(firstName);
            employee.setLastName(lastName);
            employee.setEmail(email);
            employee.setPosition(position);
            employee.setDepartment(department);
            
            if (startDate != null && !startDate.isEmpty()) {
                try {
                    employee.setStartDate(LocalDate.parse(startDate));
                } catch (Exception e) {
                    logger.warn("Could not parse start date: {}, using current date", startDate);
                    employee.setStartDate(LocalDate.now());
                }
            } else {
                employee.setStartDate(LocalDate.now());
            }
            
            Employee saved = employeeRepository.save(employee);
            logger.info("Basic employee saved with ID: {}", saved.getId());
            return saved;
            
        } catch (Exception e) {
            logger.error("Error creating basic employee: ", e);
            throw new RuntimeException("Failed to create basic employee: " + e.getMessage(), e);
        }
    }

    public Employee createEmployeeWithFiles(
            String employeeId, String firstName, String lastName, String email, String phone, String dateOfBirth, String gender, String address,
            String position, String department, String startDate, String employmentType, String basicSalary, String contractEndDate,
            String contactName, String contactPhone, String relationship
    ) {
        try {
            logger.info("Creating employee with ID: {}, firstName: {}, lastName: {}, email: {}", employeeId, firstName, lastName, email);
            
            Employee employee = new Employee();
            
            // Set the manually entered employee ID
            employee.setId(employeeId);
            
            // Required fields
            employee.setFirstName(firstName);
            employee.setLastName(lastName);
            employee.setEmail(email);
            
            // Optional personal fields - only set if not null/empty
            setIfNotEmpty(employee::setPhone, phone);
            setIfNotEmpty(employee::setDateOfBirth, dateOfBirth);
            setIfNotEmpty(employee::setGender, gender);
            setIfNotEmpty(employee::setAddress, address);
            
            // Job information
            setIfNotEmpty(employee::setPosition, position);
            setIfNotEmpty(employee::setDepartment, department);
            setIfNotEmpty(employee::setEmploymentType, employmentType);
            setIfNotEmpty(employee::setBasicSalary, basicSalary);
            setIfNotEmpty(employee::setContractEndDate, contractEndDate);
            
            // Emergency contact
            setIfNotEmpty(employee::setContactName, contactName);
            setIfNotEmpty(employee::setContactPhone, contactPhone);
            setIfNotEmpty(employee::setRelationship, relationship);
            
            // Handle start date
            if (startDate != null && !startDate.trim().isEmpty()) {
                try {
                    employee.setStartDate(LocalDate.parse(startDate));
                    logger.info("Parsed start date: {}", startDate);
                } catch (Exception e) {
                    logger.error("Error parsing start date: {}, using current date", startDate, e);
                    employee.setStartDate(LocalDate.now());
                }
            } else {
                employee.setStartDate(LocalDate.now());
                logger.info("No start date provided, using current date");
            }
            
            logger.info("Saving employee to database...");
            Employee savedEmployee = employeeRepository.save(employee);
            logger.info("Employee saved with ID: {}", savedEmployee.getId());
            
            logger.info("Employee creation completed successfully");
            return savedEmployee;
            
        } catch (Exception e) {
            logger.error("Error creating employee: ", e);
            throw new RuntimeException("Failed to create employee: " + e.getMessage(), e);
        }
    }

    private void saveFileToFolder(MultipartFile file, Path folder, Employee employee, String type) {
        try {
            if (!Files.exists(folder)) Files.createDirectories(folder);
            String filename = employee.getId() + "_" + type + "_" + file.getOriginalFilename();
            Path target = folder.resolve(filename);
            Files.copy(file.getInputStream(), target);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save file: " + file.getOriginalFilename(), e);
        }
    }

    public void delete(String id) {
        logger.info("Starting deletion process for employee: {}", id);
        
        Optional<Employee> empOpt = employeeRepository.findById(id);
        if (empOpt.isEmpty()) {
            logger.warn("Employee with ID {} not found for deletion", id);
            throw new RuntimeException("Employee not found with ID: " + id);
        }
        
        Employee employee = empOpt.get();
        
        try {
            // Clear manager references first
            logger.info("Clearing manager references...");
            employeeRepository.clearManagerReferences(id);
            
            System.out.println("Deleting user account...");
            try {
                userRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("No user account found or error deleting user: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting attendance records...");
                attendanceRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting attendance: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting payroll records...");
                payrollRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting payroll: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting leave requests...");
                leaveRequestRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting leave requests: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting performance reviews (as employee)...");
                performanceReviewRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting performance reviews as employee: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting performance reviews (as reviewer)...");
                performanceReviewRepository.deleteByReviewer(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting performance reviews as reviewer: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting reminders...");
                reminderRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting reminders: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting KPIs...");
                kpiRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting KPIs: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting documents...");
                documentRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting documents: " + ex.getMessage());
            }
            
            try {
                System.out.println("Deleting leave balances...");
                leaveBalanceRepository.deleteByEmployee(employee);
            } catch (Exception ex) {
                System.out.println("Error deleting leave balances: " + ex.getMessage());
            }
            
            logger.info("Deleting employee record...");
            try {
                employeeRepository.deleteById(id);
                logger.info("Employee deletion completed successfully: {}", id);
            } catch (Exception ex) {
                logger.error("Failed to delete employee record {}: {}", id, ex.getMessage());
                throw new RuntimeException("Failed to delete employee record: " + ex.getMessage(), ex);
            }
            
        } catch (Exception e) {
            logger.error("Error deleting employee {}: {}", id, e.getMessage(), e);
            throw new RuntimeException("Failed to delete employee and related data: " + e.getMessage(), e);
        }
    }

    /**
     * Utility method to set a field only if the value is not null or empty
     */
    private void setIfNotEmpty(java.util.function.Consumer<String> setter, String value) {
        if (value != null && !value.trim().isEmpty()) {
            setter.accept(value.trim());
            logger.debug("Set field value: {}", value.trim());
        }
    }

    /**
     * Delete from all tables that might have foreign key constraints to employees
     */
    private void deleteFromAllDependentTables(String employeeId) {
        // List of tables that commonly have employee_id foreign keys
        String[] tables = {
            "payrolls", "performance_reviews", "reminders", "kpis", 
            "documents", "leave_balances", "interviews", "offers", 
            "onboarding_plans", "applications"
        };
        
        for (String table : tables) {
            try {
                String sql = "DELETE FROM " + table + " WHERE employee_id = ?";
                int deletedRows = jdbcTemplate.update(sql, employeeId);
                if (deletedRows > 0) {
                    logger.info("Deleted {} rows from table: {} for employee: {}", deletedRows, table, employeeId);
                } else {
                    logger.debug("No rows found in table: {} for employee: {}", table, employeeId);
                }
            } catch (Exception ex) {
                logger.warn("Could not delete from table {} for employee {}: {}", table, employeeId, ex.getMessage());
                // Continue with other tables - some tables might not exist or have different column names
            }
        }
    }
}
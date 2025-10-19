package com.example.pg111.controller;

import com.example.pg111.model.Employee;
import com.example.pg111.service.EmployeeService;
import com.example.pg111.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final UserRepository userRepository;
    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

    public EmployeeController(EmployeeService employeeService, UserRepository userRepository) {
        this.employeeService = employeeService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable String id) {
        return employeeService.getEmployee(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMyEmployee(HttpSession session, HttpServletRequest request) {
        try {
            Object eid = session.getAttribute("employeeId");
            if (eid == null) {
                Object uname = session.getAttribute("username");
                if (uname != null) {
                    userRepository.findById(String.valueOf(uname)).ifPresent(user -> {
                        if (user.getEmployee() != null && user.getEmployee().getId() != null) {
                            session.setAttribute("employeeId", user.getEmployee().getId());
                        }
                    });
                    eid = session.getAttribute("employeeId");
                }
                if (eid == null && request.getCookies() != null) {
                    for (var c : request.getCookies()) {
                        if ("employeeId".equals(c.getName()) && c.getValue() != null && !c.getValue().isEmpty()) {
                            session.setAttribute("employeeId", c.getValue());
                            eid = c.getValue();
                            break;
                        }
                    }
                    if (eid == null) {
                        for (var c : request.getCookies()) {
                            if ("username".equals(c.getName())) {
                                String cookieUsername = c.getValue();
                                userRepository.findById(cookieUsername).ifPresent(user -> {
                                    if (user.getEmployee() != null && user.getEmployee().getId() != null) {
                                        session.setAttribute("employeeId", user.getEmployee().getId());
                                    }
                                });
                                eid = session.getAttribute("employeeId");
                                break;
                            }
                        }
                    }
                }
            }
            if (eid == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Employee session not found");
            }
            return employeeService.getEmployee(String.valueOf(eid))
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception ex) {
            log.error("Error resolving current employee: {}", ex.getMessage(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error resolving employee");
        }
    }


    @PostMapping("/basic")
    public ResponseEntity<?> createBasicEmployee(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("email") String email,
            @RequestParam("position") String position,
            @RequestParam("department") String department,
            @RequestParam(value = "startDate", required = false) String startDate
    ) {
        try {
            log.info("Creating basic employee: {} {}", firstName, lastName);
            Employee employee = employeeService.createBasicEmployee(firstName, lastName, email, position, department, startDate);
            return ResponseEntity.status(HttpStatus.CREATED).body(employee);
        } catch (Exception e) {
            log.error("Error creating basic employee: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to create basic employee: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createEmployee(
            @RequestParam("employeeId") String employeeId,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("email") String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam(value = "dateOfBirth", required = false) String dateOfBirth,
            @RequestParam(value = "gender", required = false) String gender,
            @RequestParam(value = "address", required = false) String address,
            @RequestParam("position") String position,
            @RequestParam("department") String department,
            @RequestParam("startDate") String startDate,
            @RequestParam(value = "employmentType", required = false) String employmentType,
            @RequestParam(value = "basicSalary", required = false) String basicSalary,
            @RequestParam(value = "contractEndDate", required = false) String contractEndDate,
            @RequestParam(value = "contactName", required = false) String contactName,
            @RequestParam(value = "contactPhone", required = false) String contactPhone,
            @RequestParam(value = "relationship", required = false) String relationship
    ) {
        try {
            log.info("Creating employee: ID: {}, {} {}, email: {}", employeeId, firstName, lastName, email);
            
            // Validate phone format (10 digits only)
            if (phone != null && !phone.trim().isEmpty() && !phone.matches("^\\d{10}$")) {
                return ResponseEntity.badRequest().body("Phone must be exactly 10 digits");
            }
            
            // Validate contact phone format (10 digits only)
            if (contactPhone != null && !contactPhone.trim().isEmpty() && !contactPhone.matches("^\\d{10}$")) {
                return ResponseEntity.badRequest().body("Contact phone must be exactly 10 digits");
            }
            
            // Validate salary (non-negative)
            if (basicSalary != null && !basicSalary.trim().isEmpty()) {
                try {
                    double salaryValue = Double.parseDouble(basicSalary);
                    if (salaryValue < 0) {
                        return ResponseEntity.badRequest().body("Basic salary cannot be negative");
                    }
                } catch (NumberFormatException e) {
                    return ResponseEntity.badRequest().body("Basic salary must be a valid number");
                }
            }
            
            // Validate required fields
            if (employeeId == null || employeeId.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Employee ID is required");
            }
            if (firstName == null || firstName.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("First name is required");
            }
            if (lastName == null || lastName.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Last name is required");
            }
            if (email == null || email.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Email is required");
            }
            if (position == null || position.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Position is required");
            }
            if (department == null || department.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Department is required");
            }
            if (startDate == null || startDate.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Start date is required");
            }
            
            // Log all non-null data received
            log.info("Received data - Phone: {}, DOB: {}, Gender: {}, Address: {}", 
                    phone, dateOfBirth, gender, address);
            log.info("Job info - Position: {}, Department: {}, StartDate: {}, EmploymentType: {}, Salary: {}, ContractEnd: {}", 
                    position, department, startDate, employmentType, basicSalary, contractEndDate);
            log.info("Emergency contact - Name: {}, Phone: {}, Relationship: {}", 
                    contactName, contactPhone, relationship);
            
            Employee employee = employeeService.createEmployeeWithFiles(
                employeeId, firstName, lastName, email, phone, dateOfBirth, gender, address,
                position, department, startDate, employmentType, basicSalary, contractEndDate,
                contactName, contactPhone, relationship
            );
            
            log.info("Employee created successfully with ID: {}", employee.getId());
            
            // Log all saved data for verification
            log.info("Saved employee data - ID: {}, Name: {} {}, Email: {}, Phone: {}", 
                    employee.getId(), employee.getFirstName(), employee.getLastName(), 
                    employee.getEmail(), employee.getPhone());
            log.info("Personal info - DOB: {}, Gender: {}, Address: {}", 
                    employee.getDateOfBirth(), employee.getGender(), employee.getAddress());
            log.info("Job info - Position: {}, Department: {}, StartDate: {}, Type: {}, Salary: {}", 
                    employee.getPosition(), employee.getDepartment(), employee.getStartDate(), 
                    employee.getEmploymentType(), employee.getBasicSalary());
            log.info("Emergency contact - Name: {}, Phone: {}, Relationship: {}", 
                    employee.getContactName(), employee.getContactPhone(), employee.getRelationship());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(employee);
            
        } catch (Exception e) {
            log.error("Error creating employee: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to create employee: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable String id, @RequestBody Employee updated) {
        if (!employeeService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
    updated.setId(id);
        return ResponseEntity.ok(employeeService.save(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable String id, @RequestParam(name = "cascade", defaultValue = "false") boolean cascade) {
        try {
            log.info("Attempting to delete employee with ID: {}", id);
            
            if (!employeeService.exists(id)) {
                log.warn("Employee with ID {} not found", id);
                return ResponseEntity.notFound().build();
            }
            
            employeeService.delete(id);
            log.info("Successfully deleted employee with ID: {}", id);
            return ResponseEntity.noContent().build();
            
        } catch (Exception e) {
            log.error("Error deleting employee with ID {}: ", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to delete employee: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}/simple")
    public ResponseEntity<?> deleteEmployeeSimple(@PathVariable String id) {
        try {
            log.info("Attempting simple delete for employee with ID: {}", id);
            
            if (!employeeService.exists(id)) {
                log.warn("Employee with ID {} not found", id);
                return ResponseEntity.notFound().build();
            }
            
            employeeService.deleteSimple(id);
            log.info("Successfully deleted employee with ID: {}", id);
            return ResponseEntity.noContent().build();
            
        } catch (Exception e) {
            log.error("Error in simple delete for employee with ID {}: ", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to delete employee: " + e.getMessage());
        }
    }
}

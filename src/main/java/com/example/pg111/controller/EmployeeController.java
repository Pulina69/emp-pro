package com.example.pg111.controller;

import com.example.pg111.model.Employee;
import com.example.pg111.service.EmployeeService;
import com.example.pg111.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    // GET all
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // GET by id
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable String id) {
        return employeeService.getEmployee(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET current logged-in employee using session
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

    // CREATE
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        if (employee.getId() == null || employee.getId().isBlank()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        if (employeeService.exists(employee.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.save(employee));
    }

    // UPDATE (replace basic fields)
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable String id, @RequestBody Employee updated) {
        if (!employeeService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        updated.setId(id); // ensure path id authoritative
        return ResponseEntity.ok(employeeService.save(updated));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {
        if (!employeeService.exists(id)) {
            return ResponseEntity.notFound().build();
        }
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

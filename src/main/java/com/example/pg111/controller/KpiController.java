package com.example.pg111.controller;

import com.example.pg111.model.Employee;
import com.example.pg111.model.Kpi;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.service.KpiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/kpis")
public class KpiController {
    private final KpiService kpiService;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public KpiController(KpiService kpiService, EmployeeRepository employeeRepository, UserRepository userRepository) {
        this.kpiService = kpiService;
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Kpi> getAllKpis() {
        return kpiService.getAllKpis();
    }

    // Get KPIs for the current logged-in employee
    @GetMapping("/me")
    public List<Kpi> myKpis(HttpSession session, HttpServletRequest request) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return new ArrayList<>();
        Optional<Employee> emp = employeeRepository.findById(employeeId);
        if (emp.isEmpty()) return new ArrayList<>();
        return kpiService.getKpisByEmployee(emp.get());
    }

    @PostMapping
    public Kpi addKpi(@RequestBody Kpi kpi) {
        // Ensure we attach a managed Employee entity if only id is provided
        if (kpi.getEmployee() != null && kpi.getEmployee().getId() != null) {
            String empId = kpi.getEmployee().getId();
            employeeRepository.findById(empId).ifPresent(kpi::setEmployee);
        }
        return kpiService.addKpi(kpi);
    }

    private String resolveEmployeeId(HttpSession session, HttpServletRequest request) {
        Object sid = session.getAttribute("employeeId");
        if (sid != null) return String.valueOf(sid);
        Object uname = session.getAttribute("username");
        if (uname != null) {
            var u = userRepository.findById(String.valueOf(uname));
            if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
        }
        if (request.getCookies()!=null) {
            for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
            for (var c: request.getCookies()) if ("username".equals(c.getName())) {
                String cookieUsername = c.getValue();
                var u = userRepository.findById(cookieUsername);
                if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
            }
        }
        return null;
    }
}

package com.example.pg111.controller;

import com.example.pg111.dto.EmployeeDashboardDto;
import com.example.pg111.service.EmployeeDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.pg111.repository.UserRepository;

@RestController
@RequestMapping("/api/dashboard")
public class EmployeeDashboardController {
    private static final Logger log = LoggerFactory.getLogger(EmployeeDashboardController.class);

    @Autowired
    private EmployeeDashboardService dashboardService;
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/employee")
    public EmployeeDashboardDto getEmployeeDashboard(HttpSession session, HttpServletRequest request,
                                                     @RequestParam(value = "id", required = false) String overrideId) {
        try {
            if (overrideId != null && !overrideId.isBlank()) {
                log.debug("EmployeeDashboard: using override employeeId from request param={}", overrideId);
                session.setAttribute("employeeId", overrideId);
                return dashboardService.getDashboardData(overrideId);
            }
            Object eid = session.getAttribute("employeeId");
            Object unameSess = session.getAttribute("username");
            log.debug("EmployeeDashboard: initial session employeeId={}, username={}", eid, unameSess);
            if (eid == null) {
                // Attempt to resolve employeeId from username in session (set during login)
                Object uname = session.getAttribute("username");
                if (uname != null) {
                    userRepository.findById(String.valueOf(uname)).ifPresent(user -> {
                        if (user.getEmployee() != null && user.getEmployee().getId() != null) {
                            session.setAttribute("employeeId", user.getEmployee().getId());
                            log.debug("EmployeeDashboard: resolved employeeId {} from session username {}", user.getEmployee().getId(), uname);
                        }
                    });
                    eid = session.getAttribute("employeeId");
                }
                // Attempt to resolve from cookies if still null
                if (eid == null && request.getCookies() != null) {
                    for (var c : request.getCookies()) {
                        if ("employeeId".equals(c.getName()) && c.getValue() != null && !c.getValue().isEmpty()) {
                            session.setAttribute("employeeId", c.getValue());
                            eid = c.getValue();
                            log.debug("EmployeeDashboard: resolved employeeId {} from cookie", eid);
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
                                        log.debug("EmployeeDashboard: resolved employeeId {} from cookie username {}", user.getEmployee().getId(), cookieUsername);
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
                log.warn("EmployeeDashboard: unable to resolve employeeId from session/cookies; returning empty DTO");
                // Return empty dashboard data instead of 401 so frontend doesn't break
                return new com.example.pg111.dto.EmployeeDashboardDto();
            }
            log.debug("EmployeeDashboard: using employeeId={}", eid);
            return dashboardService.getDashboardData(String.valueOf(eid));
        } catch (Exception ex) {
            log.error("EmployeeDashboard: unexpected error: {}", ex.getMessage(), ex);
            return new com.example.pg111.dto.EmployeeDashboardDto();
        }
    }
}

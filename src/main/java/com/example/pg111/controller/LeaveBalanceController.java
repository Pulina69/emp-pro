package com.example.pg111.controller;

import com.example.pg111.dto.LeaveBalanceDto;
import com.example.pg111.model.Employee;
import com.example.pg111.model.LeaveBalance;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.LeaveBalanceRepository;
import com.example.pg111.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/leave-balances")
public class LeaveBalanceController {
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    public LeaveBalanceController(LeaveBalanceRepository leaveBalanceRepository,
                                  EmployeeRepository employeeRepository,
                                  UserRepository userRepository) {
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public List<LeaveBalanceDto> myLeaveBalances(HttpSession session, HttpServletRequest request) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return new ArrayList<>();
        Optional<Employee> emp = employeeRepository.findById(employeeId);
        if (emp.isEmpty()) return new ArrayList<>();
        List<LeaveBalance> list = leaveBalanceRepository.findByEmployee(emp.get());
        List<LeaveBalanceDto> out = new ArrayList<>();
        for (LeaveBalance b : list) {
            String typeName = b.getLeaveType() != null ? b.getLeaveType().getName() : null;
            out.add(new LeaveBalanceDto(typeName, b.getTotalDays(), b.getUsedDays()));
        }
        return out;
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

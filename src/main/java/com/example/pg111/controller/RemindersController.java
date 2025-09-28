package com.example.pg111.controller;

import com.example.pg111.dto.ReminderItem;
import com.example.pg111.model.Employee;
import com.example.pg111.model.LeaveRequest;
import com.example.pg111.model.PerformanceReview;
import com.example.pg111.model.User;
import com.example.pg111.model.Reminder;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.LeaveRequestRepository;
import com.example.pg111.repository.PerformanceReviewRepository;
import com.example.pg111.repository.UserRepository;
import com.example.pg111.repository.ReminderRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reminders")
public class RemindersController {
    private final UserRepository userRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final EmployeeRepository employeeRepository;
    private final ReminderRepository reminderRepository;

    public RemindersController(UserRepository userRepository,
                               LeaveRequestRepository leaveRequestRepository,
                               PerformanceReviewRepository performanceReviewRepository,
                               EmployeeRepository employeeRepository,
                               ReminderRepository reminderRepository) {
        this.userRepository = userRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.performanceReviewRepository = performanceReviewRepository;
        this.employeeRepository = employeeRepository;
        this.reminderRepository = reminderRepository;
    }

    @GetMapping("/me")
    public List<ReminderItem> myReminders(HttpSession session, HttpServletRequest request) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return List.of();
        Optional<Employee> empOpt = employeeRepository.findById(employeeId);
        if (empOpt.isEmpty()) return List.of();
        Employee emp = empOpt.get();

        List<ReminderItem> out = new ArrayList<>();
    LocalDate today = LocalDate.now();
    LocalDate end = today.plusDays(30);

        // Leave reminders: upcoming approved leaves within next 30 days
        for (LeaveRequest lr : leaveRequestRepository.findByEmployee(emp)) {
            if (lr.getStatus() != null && lr.getStatus().equalsIgnoreCase("Approved") && lr.getStartDate() != null) {
                LocalDate sd = lr.getStartDate();
                if (!sd.isBefore(today) && !sd.isAfter(end)) {
                    String sev = sd.isBefore(today.plusDays(3)) ? "urgent" : sd.isBefore(today.plusDays(10)) ? "warning" : "info";
                    out.add(new ReminderItem(
                            "leave",
                            "Upcoming Leave",
                            "Your " + (lr.getLeaveType()!=null? lr.getLeaveType().getName():"leave") + " starts on " + sd,
                            sd,
                            sev
                    ));
                }
            }
        }

        // Performance review reminders: last review older than 6 months -> due soon
        List<PerformanceReview> reviews = performanceReviewRepository.findByEmployee(emp);
        reviews.sort(Comparator.comparing(PerformanceReview::getReviewDate, Comparator.nullsLast(Comparator.naturalOrder())).reversed());
        if (!reviews.isEmpty() && reviews.get(0).getReviewDate() != null) {
            LocalDate last = reviews.get(0).getReviewDate();
            LocalDate due = last.plusMonths(6);
            if (!due.isBefore(today) && !due.isAfter(end)) {
                String sev = due.isBefore(today.plusDays(3)) ? "warning" : "info";
                out.add(new ReminderItem(
                        "review",
                        "Performance Review Due",
                        "Your next performance review is due on " + due,
                        due,
                        sev
                ));
            }
        }

        // Persisted reminders: include upcoming (due date within next 30 days) and Pending status
        List<Reminder> persisted = reminderRepository.findByEmployeeAndDueDateBetween(emp, today, end);
        for (Reminder r : persisted) {
            String status = r.getStatus();
            if (status == null || status.equalsIgnoreCase("Pending")) {
                out.add(new ReminderItem(
                        "custom",
                        r.getTitle(),
                        r.getDescription(),
                        r.getDueDate(),
                        r.getSeverity() == null || r.getSeverity().isBlank() ? "info" : r.getSeverity().toLowerCase()
                ));
            }
        }

        out.sort(Comparator.comparing(ReminderItem::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())));
        return out;
    }

    private String resolveEmployeeId(HttpSession session, HttpServletRequest request) {
        Object sid = session.getAttribute("employeeId");
        if (sid != null) return String.valueOf(sid);
        Object uname = session.getAttribute("username");
        if (uname != null) {
            Optional<User> u = userRepository.findById(String.valueOf(uname));
            if (u.isPresent() && u.get().getEmployee()!=null) return u.get().getEmployee().getId();
        }
        // Optional: cookie fallback
        if (request.getCookies()!=null) {
            for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
        }
        return null;
    }
}

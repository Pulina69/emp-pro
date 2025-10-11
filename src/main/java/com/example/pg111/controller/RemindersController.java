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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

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
    public List<ReminderItem> myReminders(
            HttpSession session,
            HttpServletRequest request,
            @RequestParam(name = "days", required = false) Integer days,
            @RequestParam(name = "includeOverdue", required = false) Boolean includeOverdue
    ) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return List.of();
        Optional<Employee> empOpt = employeeRepository.findById(employeeId);
        if (empOpt.isEmpty()) return List.of();
        Employee emp = empOpt.get();

        List<ReminderItem> out = new ArrayList<>();
    LocalDate today = LocalDate.now();
        int window = days != null ? Math.max(0, Math.min(days, 365)) : 30;
        boolean incOverdue = includeOverdue == null || includeOverdue;
        LocalDate end = today.plusDays(window);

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

        for (Reminder r : reminderRepository.findByEmployee(emp)) {
            String status = r.getStatus();
            if (status != null && !status.equalsIgnoreCase("Pending")) continue;
            LocalDate due = r.getDueDate();
            if (due == null) {
                out.add(new ReminderItem(
                        "custom",
                        r.getTitle(),
                        r.getDescription(),
                        null,
                        r.getSeverity() == null || r.getSeverity().isBlank() ? "info" : r.getSeverity().toLowerCase()
                ));
                continue;
            }
            if (due.isBefore(today)) {
                if (!incOverdue) continue;
                out.add(new ReminderItem(
                        "custom",
                        r.getTitle(),
                        r.getDescription(),
                        due,
                        "urgent"
                ));
            } else if (!due.isAfter(end)) {
                String sev;
                if (due.isBefore(today.plusDays(3))) sev = "urgent";
                else if (due.isBefore(today.plusDays(10))) sev = "warning";
                else sev = (r.getSeverity() == null || r.getSeverity().isBlank()) ? "info" : r.getSeverity().toLowerCase();
                out.add(new ReminderItem(
                        "custom",
                        r.getTitle(),
                        r.getDescription(),
                        due,
                        sev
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
        if (request.getCookies()!=null) {
            for (var c: request.getCookies()) if ("employeeId".equals(c.getName())) return c.getValue();
        }
        return null;
    }

    @PostMapping("/me")
    public Reminder createReminderForMe(HttpSession session, HttpServletRequest request,
                                        @RequestBody java.util.Map<String, Object> body) {
        String employeeId = resolveEmployeeId(session, request);
        if (employeeId == null) return null;
        Optional<Employee> empOpt = employeeRepository.findById(employeeId);
        if (empOpt.isEmpty()) return null;
        Reminder r = new Reminder();
        r.setEmployee(empOpt.get());
        r.setTitle(String.valueOf(body.getOrDefault("title", "Reminder")));
        Object desc = body.get("description");
        if (desc != null) r.setDescription(String.valueOf(desc));
        Object due = body.get("dueDate");
        if (due != null && !String.valueOf(due).isBlank()) {
            r.setDueDate(LocalDate.parse(String.valueOf(due)));
        }
        Object sev = body.get("severity");
        if (sev != null) r.setSeverity(String.valueOf(sev));
        // status default handled in entity prePersist
        return reminderRepository.save(r);
    }
}

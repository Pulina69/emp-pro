packageackage com.example.emppro.controller;

import com.example.emppro.model.Attendance;
import com.example.emppro.service.AttendanceService;
import com.example.emppro.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/web")
public class WebAttendanceController {
    
    private final AttendanceService attendanceService;
    private final EmployeeService employeeService;
    
    public WebAttendanceController(AttendanceService attendanceService, EmployeeService employeeService) {
        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
    }
    
    @GetMapping("/attendance")
    public String listAttendance(Model model) {
        List<Attendance> attendances = attendanceService.getAllAttendance();
        model.addAttribute("attendances", attendances);
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "attendance-list";
    }
    
    @PostMapping("/attendance/checkin")
    public String checkIn(@RequestParam String employeeId, RedirectAttributes redirectAttributes) {
        try {
            attendanceService.checkIn(employeeId);
            redirectAttributes.addFlashAttribute("success", "Checked in successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Check-in failed: " + e.getMessage());
        }
        return "redirect:/web/attendance";
    }
    
    @PostMapping("/attendance/checkout")
    public String checkOut(@RequestParam String employeeId, RedirectAttributes redirectAttributes) {
        try {
            attendanceService.checkOut(employeeId);
            redirectAttributes.addFlashAttribute("success", "Checked out successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Check-out failed: " + e.getMessage());
        }
        return "redirect:/web/attendance";
    }
}

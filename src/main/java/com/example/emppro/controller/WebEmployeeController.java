package com.example.emppro.controller;

import com.example.emppro.model.Employee;
import com.example.emppro.model.EmployeeStatus;
import com.example.emppro.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/web")
public class WebEmployeeController {
    
    private final EmployeeService employeeService;
    
    public WebEmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    @GetMapping("/employees")
    public String listEmployees(Model model) {
        List<Employee> employees = employeeService.getAllEmployees();
        model.addAttribute("employees", employees);
        model.addAttribute("totalEmployees", employees.size());
        model.addAttribute("activeEmployees", employeeService.getActiveEmployees());
        return "employee-list";
    }
    
    @GetMapping("/employees/add")
    public String showAddEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "add-employee";
    }
    
    @PostMapping("/employees/add")
    public String addEmployee(@ModelAttribute Employee employee, 
                             RedirectAttributes redirectAttributes) {
        try {
            employee.setStatus(EmployeeStatus.ACTIVE);
            employee.setHireDate(LocalDate.now());
            employeeService.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("success", "Employee added successfully!");
            return "redirect:/web/employees";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error adding employee: " + e.getMessage());
            return "redirect:/web/employees/add";
        }
    }
    
    @GetMapping("/employees/{id}/edit")
    public String showEditEmployeeForm(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            return "edit-employee";
        }
        return "redirect:/web/employees";
    }
    
    @PostMapping("/employees/{id}/edit")
    public String updateEmployee(@PathVariable Long id, 
                                @ModelAttribute Employee employee, 
                                RedirectAttributes redirectAttributes) {
        try {
            employee.setId(id);
            employeeService.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("success", "Employee updated successfully!");
            return "redirect:/web/employees";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error updating employee: " + e.getMessage());
            return "redirect:/web/employees/" + id + "/edit";
        }
    }
    
    @PostMapping("/employees/{id}/delete")
    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            employeeService.deleteEmployee(id);
            redirectAttributes.addFlashAttribute("success", "Employee deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting employee: " + e.getMessage());
        }
        return "redirect:/web/employees";
    }
    
    @GetMapping("/employees/{id}")
    public String viewEmployee(@PathVariable Long id, Model model) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            model.addAttribute("employee", employee.get());
            return "employee-profile";
        }
        return "redirect:/web/employees";
    }
}

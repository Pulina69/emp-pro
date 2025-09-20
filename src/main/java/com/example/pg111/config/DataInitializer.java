package com.example.pg111.config;

import com.example.pg111.entity.Role;
import com.example.pg111.entity.Department;
import com.example.pg111.entity.EmployeeDetails;
import com.example.pg111.entity.Employee;
import com.example.pg111.entity.User;
import com.example.pg111.repository.RoleRepository;
import com.example.pg111.repository.DepartmentRepository;
import com.example.pg111.repository.EmployeeDetailsRepository;
import com.example.pg111.repository.EmployeeRepository;
import com.example.pg111.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private EmployeeDetailsRepository employeeDetailsRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        initializeDefaultData();
    }

    private void initializeDefaultData() {
        // Create default roles if they don't exist
        if (roleRepository.count() == 0) {
            createDefaultRoles();
        }
        
        // Create default departments if they don't exist
        if (departmentRepository.count() == 0) {
            createDefaultDepartments();
        }
        
        // Create default admin user if they don't exist
        if (userRepository.count() == 0) {
            createDefaultAdminUser();
        }
    }

    private void createDefaultRoles() {
        Role adminRole = new Role("ADMIN", "System Administrator");
        adminRole.setPermissions("{\"all\": true}");
        roleRepository.save(adminRole);

        Role hrRole = new Role("HR", "Human Resources");
        hrRole.setPermissions("{\"employees\": true, \"attendance\": true, \"leave\": true}");
        roleRepository.save(hrRole);

        Role employeeRole = new Role("EMPLOYEE", "Employee");
        employeeRole.setPermissions("{\"profile\": true, \"attendance\": true}");
        roleRepository.save(employeeRole);

        Role managerRole = new Role("MANAGER", "Manager");
        managerRole.setPermissions("{\"team\": true, \"reports\": true, \"approve\": true}");
        roleRepository.save(managerRole);
        
        System.out.println("✅ Default roles created successfully!");
    }

    private void createDefaultDepartments() {
        Department itDept = new Department("Information Technology", "IT Department");
        itDept.setLocation("Building A, Floor 3");
        departmentRepository.save(itDept);

        Department hrDept = new Department("Human Resources", "HR Department");
        hrDept.setLocation("Building A, Floor 2");
        departmentRepository.save(hrDept);

        Department financeDept = new Department("Finance", "Finance Department");
        financeDept.setLocation("Building A, Floor 1");
        departmentRepository.save(financeDept);
        
        System.out.println("✅ Default departments created successfully!");
    }

    private void createDefaultAdminUser() {
        try {
            // Create employee details for admin
            EmployeeDetails adminDetails = new EmployeeDetails("System", "Administrator", "admin@company.com");
            adminDetails.setPhone("+1234567890");
            adminDetails.setGender("Other");
            adminDetails = employeeDetailsRepository.save(adminDetails);

            // Get IT department and Admin role
            Department itDept = departmentRepository.findByDepartmentNameContainingIgnoreCase("Information Technology")
                    .stream().findFirst().orElse(null);
            Role adminRole = roleRepository.findByRoleName("ADMIN").orElse(null);

            if (itDept != null && adminRole != null) {
                // Create employee
                Employee adminEmployee = new Employee(adminDetails, "System Administrator");
                adminEmployee.setDepartment(itDept);
                adminEmployee.setEmploymentType("Full-time");
                adminEmployee.setStartDate(LocalDate.now());
                adminEmployee.setCreatedBy("SYSTEM");
                adminEmployee = employeeRepository.save(adminEmployee);

                // Create user
                User adminUser = new User();
                adminUser.setUsername("admin");
                adminUser.setEmployeeDetails(adminDetails);
                adminUser.setPasswordHash(passwordEncoder.encode("admin123"));
                adminUser.setRole(adminRole);
                adminUser.setCreatedBy("SYSTEM");
                userRepository.save(adminUser);

                System.out.println("✅ Default admin user created successfully!");
                System.out.println("   Username: admin");
                System.out.println("   Password: admin123");
            } else {
                System.err.println("❌ Failed to create admin user: Missing department or role");
            }
        } catch (Exception e) {
            System.err.println("❌ Error creating default admin user: " + e.getMessage());
        }
    }
}
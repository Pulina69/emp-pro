# Employee Management System – Unified Documentation

## Table of Contents
- [Project Structure](#project-structure)
- [RBAC Implementation Summary](#rbac-implementation-summary)
- [Getting Started & Help](#getting-started--help)

---

## Project Structure

See below for a high-level overview of the backend structure, technology stack, features, database schema, API endpoints, and security configuration.

<details>
<summary>Click to expand backend structure details</summary>

```
pg111/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── pg111/
│   │   │               ├── Pg111Application.java           # Main Spring Boot Application
│   │   │               ├── config/                         # Configuration Classes
│   │   │               │   ├── SecurityConfig.java         # Spring Security Configuration
│   │   │               │   └── WebConfig.java             # Web MVC Configuration
│   │   │               ├── controller/                     # REST Controllers & Web Controllers
│   │   │               │   ├── AuthController.java         # Authentication & Login
│   │   │               │   ├── EmployeeController.java     # Employee Management
│   │   │               │   ├── AttendanceController.java   # Attendance & Leave
│   │   │               │   ├── PayrollController.java      # Payroll & Finance
│   │   │               │   ├── PerformanceController.java  # Performance Management
│   │   │               │   ├── RecruitmentController.java  # Recruitment & Onboarding
│   │   │               │   └── SystemController.java       # System Management
│   │   │               ├── entity/                         # JPA Entity Classes
│   │   │               │   ├── User.java                   # System Users
│   │   │               │   ├── Role.java                   # User Roles
│   │   │               │   ├── Department.java             # Departments
│   │   │               │   ├── Employee.java               # Employee Information
│   │   │               │   ├── Attendance.java             # Attendance Records
│   │   │               │   ├── LeaveType.java              # Leave Types
│   │   │               │   ├── LeaveRequest.java           # Leave Requests
│   │   │               │   ├── Payroll.java                # Payroll Records
│   │   │               │   ├── PerformanceReview.java      # Performance Reviews
│   │   │               │   └── JobPosting.java             # Job Postings
│   │   │               ├── repository/                     # Data Access Layer
│   │   │               │   ├── UserRepository.java         # User Data Access
│   │   │               │   ├── EmployeeRepository.java     # Employee Data Access
│   │   │               │   ├── AttendanceRepository.java   # Attendance Data Access
│   │   │               │   ├── LeaveRequestRepository.java # Leave Request Data Access
│   │   │               │   └── PayrollRepository.java      # Payroll Data Access
│   │   │               └── service/                        # Business Logic Layer
│   │   │                   ├── UserService.java           # User Business Logic
│   │   │                   ├── EmployeeService.java       # Employee Business Logic
│   │   │                   └── AttendanceService.java     # Attendance Business Logic
│   │   └── resources/
│   │       ├── application.properties                      # Application Configuration
│   │       ├── static/                                     # Static Web Resources
│   │       │   └── styles.css                             # CSS Styles
│   │       ├── index.html                                  # Login Page
│   │       ├── dashboard.html                              # Dashboard Page
│   │       ├── employee/                                   # Employee Management Pages
│   │       │   ├── employee.html                          # Employee List
│   │       │   ├── add-employee.html                      # Add Employee Form
│   │       │   ├── employee-profile.html                  # Employee Profile
│   │       │   └── employee-reminders.html                # Employee Reminders
│   │       ├── attendance/                                 # Attendance Management Pages
│   │       │   ├── attendance.html                        # Attendance Dashboard
│   │       │   ├── daily-attendance.html                  # Daily Attendance
│   │       │   └── leave-management.html                  # Leave Management
│   │       ├── payroll/                                    # Payroll Management Pages
│   │       │   ├── payroll.html                           # Payroll Dashboard
│   │       │   ├── salary-calculation.html                # Salary Calculation
│   │       │   └── payslip-generation.html                # Payslip Generation
│   │       ├── performance/                                # Performance Management Pages
│   │       │   ├── performance.html                       # Performance Dashboard
│   │       │   ├── kpi-tracking.html                      # KPI Tracking
│   │       │   └── performance-reviews.html               # Performance Reviews
│   │       ├── recruitment/                                # Recruitment Management Pages
│   │       │   ├── recruitment.html                       # Recruitment Dashboard
│   │       │   ├── job-posting.html                       # Job Posting
│   │       │   ├── application-tracking.html              # Application Tracking
│   │       │   ├── interview-scheduling.html              # Interview Scheduling
│   │       │   └── onboarding-checklist.html              # Onboarding Checklist
│   │       └── system/                                     # System Management Pages
│   │           ├── system.html                            # System Dashboard
│   │           ├── user-management.html                   # User Management
│   │           ├── data-backup.html                       # Data Backup
│   │           └── system-analytics.html                  # System Analytics
│   └── test/
│       └── java/
│           └── com/
│               └── example/
│                   └── pg111/
│                       └── Pg111ApplicationTests.java     # Test Classes
├── database/                                               # Database Scripts
│   ├── 01_create_database.sql                            # Database Creation
│   ├── 02_create_tables.sql                              # Table Creation
│   ├── 04_test_queries.sql                               # Test Queries
│   └── README.md                                          # Database Setup Guide
├── pom.xml                                                # Maven Dependencies
├── HELP.md                                                # Spring Boot Help
└── mvnw, mvnw.cmd                                         # Maven Wrapper
```

</details>

---

## RBAC Implementation Summary

The system uses a robust Role-Based Access Control (RBAC) model with multiple roles (ADMIN, HR, EMPLOYEE, FINANCE, MANAGER, RECRUITMENT, IT_ADMIN) and fine-grained permissions for each module and action. Highlights include:

- **Granular Permissions:** Each role has specific access to modules and actions (CRUD, view, approve, manage, etc.)
- **Technical Implementation:**
  - Permission constants and mappings in `RolePermissions.java`
  - Permission checks in `PermissionService.java`
  - Security configuration in `SecurityConfig.java`
  - Method-level and URL-based security
  - Dynamic module visibility and session management
- **Security Benefits:**
  - Principle of least privilege
  - Separation of duties
  - Scalable and auditable permission system
  - Frontend integration for module visibility

<details>
<summary>Click to expand full RBAC details</summary>

<!-- Full content from RBAC_IMPLEMENTATION_SUMMARY.md goes here -->

</details>

---

## Getting Started & Help

### Quick Start

1. **Database Setup:**
   - Run the SQL scripts in the `database/` folder to create and initialize the database.
2. **Configure Application:**
   - Edit `src/main/resources/application.properties` with your database connection details.
3. **Run the Application:**
   - Use Maven: `mvn spring-boot:run`
   - Default login: `admin/admin123`
4. **Access the System:**
   - Open [http://localhost:8080](http://localhost:8080) in your browser.

### Reference & Help

- [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.4/maven-plugin)
- [Create an OCI image](https://docs.spring.io/spring-boot/3.5.4/maven-plugin/build-image.html)

---

## Additional Notes
- For full backend structure, see the expandable section above.
- For detailed RBAC roles and permissions, expand the RBAC section.
- For troubleshooting and further help, see the links above or the `HELP.md` file.

---

This README unifies the backend structure, RBAC implementation, and help resources for the Employee Management System.

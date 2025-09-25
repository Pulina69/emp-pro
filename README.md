# Employee Management System - University Project# Employee Management System – Unified Documentation



A simple Employee Management System built with Spring Boot for university coursework.## Table of Contents

- [Project Structure](#project-structure)

## 🚀 Technologies Used- [RBAC Implementation Summary](#rbac-implementation-summary)

- [Getting Started & Help](#getting-started--help)

- **Java 21** - Programming language

- **Spring Boot 3.3.3** - Framework---

- **Spring Data JPA** - Data access

- **Thymeleaf** - Template engine for web pages## Project Structure

- **SQL Server** - Database

- **Maven** - Build toolSee below for a high-level overview of the backend structure, technology stack, features, database schema, API endpoints, and security configuration.



## 📋 Features<details>

<summary>Click to expand backend structure details</summary>

### Web Interface

- Dashboard with employee statistics```

- Employee list with paginationpg111/

- Add new employees├── src/

- Edit employee information  │   ├── main/

- Delete employees (soft delete)│   │   ├── java/

- Search employees by name or code│   │   │   └── com/

- Employee profile view│   │   │       └── example/

│   │   │           └── pg111/

### REST API│   │   │               ├── Pg111Application.java           # Main Spring Boot Application

- GET `/api/employees` - Get all employees│   │   │               ├── config/                         # Configuration Classes

- GET `/api/employees/{id}` - Get employee by ID│   │   │               │   ├── SecurityConfig.java         # Spring Security Configuration

- POST `/api/employees` - Create new employee│   │   │               │   └── WebConfig.java             # Web MVC Configuration

- PUT `/api/employees/{id}` - Update employee│   │   │               ├── controller/                     # REST Controllers & Web Controllers

- DELETE `/api/employees/{id}` - Delete employee│   │   │               │   ├── AuthController.java         # Authentication & Login

- GET `/api/employees/search?searchTerm=...` - Search employees│   │   │               │   ├── EmployeeController.java     # Employee Management

│   │   │               │   ├── AttendanceController.java   # Attendance & Leave

## 🛠️ Setup Instructions│   │   │               │   ├── PayrollController.java      # Payroll & Finance

│   │   │               │   ├── PerformanceController.java  # Performance Management

### Prerequisites│   │   │               │   ├── RecruitmentController.java  # Recruitment & Onboarding

- Java 21 installed│   │   │               │   └── SystemController.java       # System Management

- SQL Server running│   │   │               ├── entity/                         # JPA Entity Classes

- Maven installed│   │   │               │   ├── User.java                   # System Users

│   │   │               │   ├── Role.java                   # User Roles

### Database Setup│   │   │               │   ├── Department.java             # Departments

1. Create a database named `EmployeeManagementSystem`│   │   │               │   ├── Employee.java               # Employee Information

2. Update database credentials in `src/main/resources/application.properties`:│   │   │               │   ├── Attendance.java             # Attendance Records

   ```properties│   │   │               │   ├── LeaveType.java              # Leave Types

   spring.datasource.username=your_username│   │   │               │   ├── LeaveRequest.java           # Leave Requests

   spring.datasource.password=your_password│   │   │               │   ├── Payroll.java                # Payroll Records

   ```│   │   │               │   ├── PerformanceReview.java      # Performance Reviews

│   │   │               │   └── JobPosting.java             # Job Postings

### Running the Application│   │   │               ├── repository/                     # Data Access Layer

1. Clone the repository│   │   │               │   ├── UserRepository.java         # User Data Access

2. Navigate to project directory│   │   │               │   ├── EmployeeRepository.java     # Employee Data Access

3. Run the following commands:│   │   │               │   ├── AttendanceRepository.java   # Attendance Data Access

│   │   │               │   ├── LeaveRequestRepository.java # Leave Request Data Access

```bash│   │   │               │   └── PayrollRepository.java      # Payroll Data Access

# Build the project│   │   │               └── service/                        # Business Logic Layer

mvn clean install│   │   │                   ├── UserService.java           # User Business Logic

│   │   │                   ├── EmployeeService.java       # Employee Business Logic

# Run the application│   │   │                   └── AttendanceService.java     # Attendance Business Logic

mvn spring-boot:run│   │   └── resources/

```│   │       ├── application.properties                      # Application Configuration

│   │       ├── static/                                     # Static Web Resources

### Accessing the Application│   │       │   └── styles.css                             # CSS Styles

- **Web Interface**: http://localhost:8080│   │       ├── index.html                                  # Login Page

- **REST API**: http://localhost:8080/api/employees│   │       ├── dashboard.html                              # Dashboard Page

│   │       ├── employee/                                   # Employee Management Pages

## 📁 Project Structure│   │       │   ├── employee.html                          # Employee List

│   │       │   ├── add-employee.html                      # Add Employee Form

```│   │       │   ├── employee-profile.html                  # Employee Profile

src/│   │       │   └── employee-reminders.html                # Employee Reminders

├── main/│   │       ├── attendance/                                 # Attendance Management Pages

│   ├── java/com/example/pg111/│   │       │   ├── attendance.html                        # Attendance Dashboard

│   │   ├── controller/          # Web and REST controllers│   │       │   ├── daily-attendance.html                  # Daily Attendance

│   │   ├── entity/              # JPA entities│   │       │   └── leave-management.html                  # Leave Management

│   │   ├── repository/          # Data access repositories│   │       ├── payroll/                                    # Payroll Management Pages

│   │   ├── service/             # Business logic services│   │       │   ├── payroll.html                           # Payroll Dashboard

│   │   └── Pg111Application.java # Main application class│   │       │   ├── salary-calculation.html                # Salary Calculation

│   └── resources/│   │       │   └── payslip-generation.html                # Payslip Generation

│       ├── static/              # CSS, JS files│   │       ├── performance/                                # Performance Management Pages

│       ├── templates/           # HTML templates│   │       │   ├── performance.html                       # Performance Dashboard

│       └── application.properties # Configuration│   │       │   ├── kpi-tracking.html                      # KPI Tracking

```│   │       │   └── performance-reviews.html               # Performance Reviews

│   │       ├── recruitment/                                # Recruitment Management Pages

## 🗄️ Database Schema│   │       │   ├── recruitment.html                       # Recruitment Dashboard

│   │       │   ├── job-posting.html                       # Job Posting

The system uses the following main entities:│   │       │   ├── application-tracking.html              # Application Tracking

- **Employee** - Main employee information│   │       │   ├── interview-scheduling.html              # Interview Scheduling

- **EmployeeDetails** - Personal details (name, email, phone, etc.)│   │       │   └── onboarding-checklist.html              # Onboarding Checklist

- **Department** - Department information│   │       └── system/                                     # System Management Pages

- **Users** - System users│   │           ├── system.html                            # System Dashboard

- **Roles** - User roles│   │           ├── user-management.html                   # User Management

│   │           ├── data-backup.html                       # Data Backup

## 🌐 API Usage Examples│   │           └── system-analytics.html                  # System Analytics

│   └── test/

### Get All Employees│       └── java/

```bash│           └── com/

GET http://localhost:8080/api/employees│               └── example/

```│                   └── pg111/

│                       └── Pg111ApplicationTests.java     # Test Classes

### Create New Employee├── database/                                               # Database Scripts

```bash│   ├── 01_create_database.sql                            # Database Creation

POST http://localhost:8080/api/employees│   ├── 02_create_tables.sql                              # Table Creation

Content-Type: application/json│   ├── 04_test_queries.sql                               # Test Queries

│   └── README.md                                          # Database Setup Guide

{├── pom.xml                                                # Maven Dependencies

    "employeeCode": "EMP001",├── HELP.md                                                # Spring Boot Help

    "position": "Software Developer",└── mvnw, mvnw.cmd                                         # Maven Wrapper

    "employmentType": "Full-time",```

    "basicSalary": 50000

}</details>

```

---

### Search Employees

```bash## RBAC Implementation Summary

GET http://localhost:8080/api/employees/search?searchTerm=John

```The system uses a robust Role-Based Access Control (RBAC) model with multiple roles (ADMIN, HR, EMPLOYEE, FINANCE, MANAGER, RECRUITMENT, IT_ADMIN) and fine-grained permissions for each module and action. Highlights include:



## 📊 Features Overview- **Granular Permissions:** Each role has specific access to modules and actions (CRUD, view, approve, manage, etc.)

- **Technical Implementation:**

### Core Functionality  - Permission constants and mappings in `RolePermissions.java`

- ✅ Employee CRUD operations  - Permission checks in `PermissionService.java`

- ✅ Search and filter employees  - Security configuration in `SecurityConfig.java`

- ✅ Department management  - Method-level and URL-based security

- ✅ Basic reporting (employee count, birthdays)  - Dynamic module visibility and session management

- ✅ REST API endpoints- **Security Benefits:**

- ✅ Web interface with forms  - Principle of least privilege

- ✅ Pagination support  - Separation of duties

  - Scalable and auditable permission system

### University Project Requirements  - Frontend integration for module visibility

- ✅ Database integration with JPA/Hibernate

- ✅ Spring Boot framework usage<details>

- ✅ MVC architecture pattern<summary>Click to expand full RBAC details</summary>

- ✅ RESTful web services

- ✅ Web interface with HTML/CSS<!-- Full content from RBAC_IMPLEMENTATION_SUMMARY.md goes here -->

- ✅ CRUD operations

- ✅ Data validation</details>

- ✅ Clean code structure

---

## 🔧 Configuration

## Getting Started & Help

### Application Properties

Key configuration settings in `application.properties`:### Quick Start



```properties1. **Database Setup:**

# Database   - Run the SQL scripts in the `database/` folder to create and initialize the database.

spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=EmployeeManagementSystem2. **Configure Application:**

spring.jpa.hibernate.ddl-auto=update   - Edit `src/main/resources/application.properties` with your database connection details.

3. **Run the Application:**

# Server   - Use Maven: `mvn spring-boot:run`

server.port=8080   - Default login: `admin/admin123`

4. **Access the System:**

# Logging   - Open [http://localhost:8080](http://localhost:8080) in your browser.

logging.level.com.example.pg111=INFO

```### Reference & Help



## 📝 Notes for University Project- [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)

- [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.4/maven-plugin)

This is a simplified version suitable for university coursework with:- [Create an OCI image](https://docs.spring.io/spring-boot/3.5.4/maven-plugin/build-image.html)

- **No complex security** - Basic authentication removed for simplicity

- **No caching** - Removed Redis/Caffeine caching layers---

- **No metrics** - Removed performance monitoring

- **Simple error handling** - Basic try-catch blocks## Additional Notes

- **Minimal dependencies** - Only essential Spring Boot starters- For full backend structure, see the expandable section above.

- **Clear code structure** - Easy to understand and modify- For detailed RBAC roles and permissions, expand the RBAC section.

- For troubleshooting and further help, see the links above or the `HELP.md` file.

## 🎓 Academic Learning Outcomes

---

This project demonstrates:## Entities and Relationships

- Spring Boot application development

- Database design and JPA usage```mermaid

- RESTful web service implementationerDiagram

- MVC pattern implementation    %% Chen Notation style diagram

- Frontend-backend integration    EmployeeDetails ||--|| Employees : "is detailed in"

- Build tool usage (Maven)    EmployeeDetails ||--|| Users : "is linked to"

- Version control practices    Roles ||--o{ Users : "has"

    Users ||--o{ SystemLogs : "generates"

## 🤝 Usage Tips    Users ||--o{ DataBackups : "creates"

    Departments ||--o{ Employees : "contains"

1. **Development**: Use `mvn spring-boot:run` for quick testing    Employees ||--o{ Employees : "manages"

2. **Database**: The application will create tables automatically    Employees ||--o{ Departments : "manages"

3. **API Testing**: Use Postman or browser for API testing    Employees ||--o{ Attendance : "has"

4. **Web Interface**: Navigate through different pages using the menu    Employees ||--o{ LeaveRequests : "submits"

5. **Data**: Add sample employee data through the web interface    Employees ||--o{ LeaveRequests : "approves"

    Employees ||--o{ LeaveBalance : "has"

---    Employees ||--o{ EmployeeSalaryStructure : "has"

    Employees ||--o{ Payroll : "receives"

**Created for University Project** - Simplified Employee Management System    Employees ||--o{ PerformanceReviews : "receives"

*Spring Boot 3.3.3 | Java 21 | SQL Server*    Employees ||--o{ PerformanceReviews : "conducts"
    Employees ||--o{ KPITracking : "has"
    Employees ||--o{ EmergencyContacts : "has"
    Employees ||--o{ Documents : "owns"
    Employees ||--o{ JobApplications : "handles"
    Employees ||--o{ InterviewSchedule : "conducts"
    LeaveTypes ||--o{ LeaveRequests : "categorizes"
    LeaveTypes ||--o{ LeaveBalance : "defines"
    SalaryComponents ||--o{ EmployeeSalaryStructure : "composes"
    Payroll ||--o{ Payslips : "generates"
    JobPostings ||--o{ JobApplications : "receives"
    JobApplications ||--o{ InterviewSchedule : "requires"
    
    EmployeeDetails {
        int EmployeeDetailsID PK
        string FirstName
        string LastName
        string Email
        string Phone
        date DateOfBirth
        string Gender
        string Address
    }
    
    Roles {
        int RoleID PK
        string RoleName
        string Description
        string Permissions
        boolean IsActive
        datetime CreatedDate
    }
    
    Users {
        string Username PK
        int EmployeeDetailsID FK
        string PasswordHash
        int RoleID FK
        boolean IsActive
        datetime LastLogin
        int FailedLoginAttempts
        boolean AccountLocked
        datetime LockoutTime
        datetime CreatedDate
        string CreatedBy
        datetime ModifiedDate
        string ModifiedBy
    }
    
    Departments {
        int DepartmentID PK
        string DepartmentName
        string Description
        int ManagerID FK
        decimal Budget
        string Location
        boolean IsActive
        datetime CreatedDate
        int CreatedBy FK
    }
    
    Employees {
        int EmployeeID PK
        int EmployeeDetailsID FK
        int DepartmentID FK
        string Position
        int ManagerID FK
        string EmploymentType
        date StartDate
        date EndDate
        decimal BasicSalary
        string MaritalStatus
        string Nationality
        string IdentificationNumber
        boolean IsActive
        datetime CreatedDate
        string CreatedBy
        datetime ModifiedDate
        string ModifiedBy
    }
    
    Attendance {
        int AttendanceID PK
        int EmployeeID FK
        date AttendanceDate
        time CheckInTime
        time CheckOutTime
        decimal WorkingHours
        string Status
        string Notes
        string Location
        boolean IsOvertimeApproved
        decimal OvertimeHours
        datetime CreatedDate
        int CreatedBy FK
        datetime ModifiedDate
        int ModifiedBy FK
    }
    
    LeaveTypes {
        int LeaveTypeID PK
        string LeaveTypeName
        int MaxDaysPerYear
        boolean CarryForward
        boolean RequiresApproval
        boolean IsActive
        datetime CreatedDate
    }
    
    LeaveRequests {
        int LeaveRequestID PK
        int EmployeeID FK
        int LeaveTypeID FK
        date StartDate
        date EndDate
        int TotalDays
        string Reason
        string Status
        int ApprovedBy FK
        datetime ApprovedDate
        string RejectionReason
        datetime RequestDate
        datetime ModifiedDate
    }
    
    LeaveBalance {
        int LeaveBalanceID PK
        int EmployeeID FK
        int LeaveTypeID FK
        int Year
        int AllocatedDays
        int UsedDays
        int CarriedForwardDays
        int RemainingDays
        datetime LastUpdated
    }
    
    SalaryComponents {
        int ComponentID PK
        string ComponentName
        string ComponentType
        boolean IsPercentage
        boolean IsTaxable
        boolean IsStatutory
        boolean IsActive
        datetime CreatedDate
    }
    
    EmployeeSalaryStructure {
        int SalaryStructureID PK
        int EmployeeID FK
        int ComponentID FK
        decimal Amount
        decimal Percentage
        date EffectiveDate
        date EndDate
        boolean IsActive
        datetime CreatedDate
        int CreatedBy FK
    }
    
    Payroll {
        int PayrollID PK
        int EmployeeID FK
        int PayPeriodMonth
        int PayPeriodYear
        int WorkingDays
        int PresentDays
        decimal GrossSalary
        decimal TotalEarnings
        decimal TotalDeductions
        decimal NetSalary
        decimal OvertimeHours
        decimal OvertimePay
        decimal Bonus
        decimal Tax
        decimal SocialSecurity
        string Status
        datetime ProcessedDate
        int ProcessedBy FK
        datetime PaidDate
        string PaymentMethod
        datetime CreatedDate
    }
    
    Payslips {
        int PayslipID PK
        int PayrollID FK
        string PayslipNumber
        string PayslipData
        datetime GeneratedDate
        int GeneratedBy FK
        boolean IsEmailSent
        datetime EmailSentDate
    }
    
    PerformanceReviews {
        int ReviewID PK
        int EmployeeID FK
        int ReviewerID FK
        date ReviewPeriodStart
        date ReviewPeriodEnd
        string ReviewType
        decimal OverallRating
        string Goals
        string Achievements
        string AreasForImprovement
        string ManagerComments
        string EmployeeComments
        string Status
        date DueDate
        datetime CreatedDate
        datetime CompletedDate
        datetime AcknowledgedDate
    }
    
    KPITracking {
        int KPIID PK
        int EmployeeID FK
        string KPIName
        string KPICategory
        decimal Target
        decimal Actual
        string Unit
        decimal Percentage
        int TrackingMonth
        int TrackingYear
        string Comments
        datetime CreatedDate
        int CreatedBy FK
    }
    
    JobPostings {
        int JobID PK
        string JobTitle
        string JobCode
        int DepartmentID FK
        string JobDescription
        string Requirements
        string Qualifications
        string Location
        string EmploymentType
        decimal SalaryRangeMin
        decimal SalaryRangeMax
        string ExperienceRequired
        int NumberOfPositions
        datetime PostedDate
        date ClosingDate
        string Status
        int PostedBy FK
        boolean IsInternal
    }
    
    JobApplications {
        int ApplicationID PK
        int JobID FK
        string ApplicantName
        string Email
        string Phone
        string ResumeFile
        string CoverLetter
        string Experience
        string Education
        string Skills
        decimal ExpectedSalary
        date AvailableStartDate
        datetime ApplicationDate
        string Status
        string RejectionReason
        string Notes
        int AssignedTo FK
    }
    
    InterviewSchedule {
        int InterviewID PK
        int ApplicationID FK
        int InterviewRound
        datetime InterviewDate
        string InterviewType
        int InterviewerID FK
        int Duration
        string Location
        string MeetingLink
        string Questions
        string InterviewerNotes
        decimal Rating
        string Recommendation
        string Status
        datetime CreatedDate
        int CreatedBy FK
    }
    
    EmergencyContacts {
        int ContactID PK
        int EmployeeID FK
        string ContactName
        string Relationship
        string Phone
        string AlternatePhone
        string Email
        string Address
        boolean IsPrimary
        datetime CreatedDate
    }
    
    Documents {
        int DocumentID PK
        int EmployeeID FK
        string DocumentType
        string DocumentCategory
        string FileName
        string OriginalFileName
        string FilePath
        bigint FileSize
        string MimeType
        string Description
        date ExpiryDate
        boolean IsConfidential
        datetime UploadDate
        int UploadedBy FK
    }
    
    SystemLogs {
        int LogID PK
        int UserID FK
        string Action
        string Module
        string Description
        string IPAddress
        string UserAgent
        string SessionID
        datetime LogDate
        string LogLevel
        string Status
        string ErrorDetails
    }
    
    DataBackups {
        int BackupID PK
        string BackupName
        string BackupType
        datetime BackupDate
        string BackupPath
        bigint BackupSize
        int Duration
        string Status
        string ErrorMessage
        date RetentionDate
        boolean IsAutomatic
        int CreatedBy FK
    }
```
This README unifies the backend structure, RBAC implementation, and help resources for the Employee Management System.


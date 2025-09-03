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
## Entities and Relationships

```mermaid
erDiagram
    %% Chen Notation style diagram
    EmployeeDetails ||--|| Employees : "is detailed in"
    EmployeeDetails ||--|| Users : "is linked to"
    Roles ||--o{ Users : "has"
    Users ||--o{ SystemLogs : "generates"
    Users ||--o{ DataBackups : "creates"
    Departments ||--o{ Employees : "contains"
    Employees ||--o{ Employees : "manages"
    Employees ||--o{ Departments : "manages"
    Employees ||--o{ Attendance : "has"
    Employees ||--o{ LeaveRequests : "submits"
    Employees ||--o{ LeaveRequests : "approves"
    Employees ||--o{ LeaveBalance : "has"
    Employees ||--o{ EmployeeSalaryStructure : "has"
    Employees ||--o{ Payroll : "receives"
    Employees ||--o{ PerformanceReviews : "receives"
    Employees ||--o{ PerformanceReviews : "conducts"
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


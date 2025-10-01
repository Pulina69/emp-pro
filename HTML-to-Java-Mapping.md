# HTML Files to Java Classes Mapping

This document provides a comprehensive mapping of each HTML file in the Employee Management System to its related Java classes in the backend.

## Project Structure Overview

- **Frontend**: HTML files located in `src/main/resources/static/`
- **Backend**: Java classes organized in `src/main/java/com/example/pg111/`
  - **Controllers**: Handle HTTP requests and responses
  - **Services**: Business logic implementation
  - **Models**: Entity classes representing database tables
  - **Repositories**: Data access layer (JPA repositories)
  - **DTOs**: Data Transfer Objects for API communication

---

## Main Login Page

### `index.html`
**Location**: `src/main/resources/static/index.html`

**Related Java Classes**:
- **Controller**: `AuthController.java`
- **Service**: `AuthService.java`
- **Model**: `User.java`, `Role.java`
- **Repository**: `UserRepository.java`, `RoleRepository.java`

**Functionality**: Main login page with role-based authentication

---

## Dashboard Module

### `admin_dashboard.html`
**Location**: `src/main/resources/static/dashboard/admin_dashboard.html`

**Related Java Classes**:
- **Controller**: `DashboardController.java`
- **Service**: `DashboardService.java`, `AdminService.java`
- **Model**: `Employee.java`, `User.java`, `SystemLog.java`
- **Repository**: `EmployeeRepository.java`, `UserRepository.java`, `SystemLogRepository.java`

**Functionality**: Administrator dashboard with system overview and management capabilities

### `employee_dashboard.html`
**Location**: `src/main/resources/static/dashboard/employee_dashboard.html`

**Related Java Classes**:
- **Controller**: `EmployeeDashboardController.java`, `DashboardController.java`
- **Service**: `EmployeeDashboardService.java`, `EmployeeService.java`
- **Model**: `Employee.java`, `Attendance.java`, `LeaveRequest.java`, `Payroll.java`
- **Repository**: `EmployeeRepository.java`, `AttendanceRepository.java`, `LeaveRequestRepository.java`, `PayrollRepository.java`

**Functionality**: Employee personal dashboard with attendance, leave, and payroll information

### `finance_dashboard.html`
**Location**: `src/main/resources/static/dashboard/finance_dashboard.html`

**Related Java Classes**:
- **Controller**: `FinanceController.java`, `PayrollController.java`
- **Service**: `PayrollService.java`, `EmployeeService.java`
- **Model**: `Payroll.java`, `Employee.java`
- **Repository**: `PayrollRepository.java`, `EmployeeRepository.java`

**Functionality**: Finance team dashboard for payroll and financial management

### `hr_dashboard.html`
**Location**: `src/main/resources/static/dashboard/hr_dashboard.html`

**Related Java Classes**:
- **Controller**: `HrDashboardController.java`, `EmployeeController.java`, `LeaveController.java`
- **Service**: `EmployeeService.java`, `LeaveService.java`, `RecruitmentService.java`
- **Model**: `Employee.java`, `LeaveRequest.java`, `Job.java`, `Application.java`
- **Repository**: `EmployeeRepository.java`, `LeaveRequestRepository.java`, `JobRepository.java`, `ApplicationRepository.java`

**Functionality**: HR dashboard for employee management, recruitment, and leave management

### `it_dashboard.html`
**Location**: `src/main/resources/static/dashboard/it_dashboard.html`

**Related Java Classes**:
- **Controller**: `ItDashboardController.java`, `SystemLogController.java`
- **Service**: `SystemLogService.java`, `BackupService.java`
- **Model**: `SystemLog.java`, `User.java`
- **Repository**: `SystemLogRepository.java`, `UserRepository.java`

**Functionality**: IT dashboard for system monitoring and user management

### `manager_dashboard.html`
**Location**: `src/main/resources/static/dashboard/manager_dashboard.html`

**Related Java Classes**:
- **Controller**: `DashboardController.java`, `EmployeeController.java`, `PerformanceController.java`
- **Service**: `EmployeeService.java`, `PerformanceService.java`, `DashboardService.java`
- **Model**: `Employee.java`, `PerformanceReview.java`, `Kpi.java`
- **Repository**: `EmployeeRepository.java`, `PerformanceReviewRepository.java`, `KpiRepository.java`

**Functionality**: Manager dashboard for team management and performance tracking

---

## Employee Management Module

### `employee.html`
**Location**: `src/main/resources/static/employee/employee.html`

**Related Java Classes**:
- **Controller**: `EmployeeController.java`
- **Service**: `EmployeeService.java`
- **Model**: `Employee.java`, `Department.java`
- **Repository**: `EmployeeRepository.java`, `DepartmentRepository.java`

**Functionality**: Employee listing and search functionality

### `add-employee.html`
**Location**: `src/main/resources/static/employee/add-employee.html`

**Related Java Classes**:
- **Controller**: `EmployeeController.java`, `DepartmentController.java`
- **Service**: `EmployeeService.java`, `DepartmentService.java`
- **Model**: `Employee.java`, `Department.java`, `User.java`
- **Repository**: `EmployeeRepository.java`, `DepartmentRepository.java`, `UserRepository.java`

**Functionality**: Add new employee with department assignment

### `employee-profile.html`
**Location**: `src/main/resources/static/employee/employee-profile.html`

**Related Java Classes**:
- **Controller**: `EmployeeController.java`, `DocumentController.java`
- **Service**: `EmployeeService.java`, `DocumentService.java`
- **Model**: `Employee.java`, `Document.java`
- **Repository**: `EmployeeRepository.java`, `DocumentRepository.java`

**Functionality**: Employee profile management and document handling

### `employee-reminders.html`
**Location**: `src/main/resources/static/employee/employee-reminders.html`

**Related Java Classes**:
- **Controller**: `RemindersController.java`
- **Service**: `EmployeeService.java`
- **Model**: `Reminder.java`, `Employee.java`
- **Repository**: `ReminderRepository.java`, `EmployeeRepository.java`

**Functionality**: Employee reminder and notification management

---

## Attendance Management Module

### `attendance.html`
**Location**: `src/main/resources/static/attendance/attendance.html`

**Related Java Classes**:
- **Controller**: `AttendanceController.java`
- **Service**: `AttendanceService.java`
- **Model**: `Attendance.java`, `Employee.java`
- **Repository**: `AttendanceRepository.java`, `EmployeeRepository.java`

**Functionality**: Attendance tracking and management

### `daily-attendance.html`
**Location**: `src/main/resources/static/attendance/daily-attendance.html`

**Related Java Classes**:
- **Controller**: `AttendanceController.java`
- **Service**: `AttendanceService.java`
- **Model**: `Attendance.java`, `Employee.java`
- **Repository**: `AttendanceRepository.java`, `EmployeeRepository.java`

**Functionality**: Daily attendance reports and check-in/check-out functionality

### `leave-management.html`
**Location**: `src/main/resources/static/attendance/leave-management.html`

**Related Java Classes**:
- **Controller**: `LeaveController.java`, `LeaveRequestController.java`
- **Service**: `LeaveService.java`, `LeaveRequestService.java`
- **Model**: `LeaveRequest.java`, `LeaveType.java`, `LeaveBalance.java`, `Employee.java`
- **Repository**: `LeaveRequestRepository.java`, `LeaveTypeRepository.java`, `LeaveBalanceRepository.java`, `EmployeeRepository.java`

**Functionality**: Leave request management and approval workflow

---

## Payroll Management Module

### `payroll.html`
**Location**: `src/main/resources/static/payroll/payroll.html`

**Related Java Classes**:
- **Controller**: `PayrollController.java`
- **Service**: `PayrollService.java`
- **Model**: `Payroll.java`, `Employee.java`
- **Repository**: `PayrollRepository.java`, `EmployeeRepository.java`

**Functionality**: Payroll processing and management

### `payslip-generation.html`
**Location**: `src/main/resources/static/payroll/payslip-generation.html`

**Related Java Classes**:
- **Controller**: `PayrollController.java`
- **Service**: `PayrollService.java`
- **Model**: `Payroll.java`, `Employee.java`
- **Repository**: `PayrollRepository.java`, `EmployeeRepository.java`

**Functionality**: Payslip generation and download

### `salary-calculation.html`
**Location**: `src/main/resources/static/payroll/salary-calculation.html`

**Related Java Classes**:
- **Controller**: `PayrollController.java`
- **Service**: `PayrollService.java`
- **Model**: `Payroll.java`, `Employee.java`, `Attendance.java`
- **Repository**: `PayrollRepository.java`, `EmployeeRepository.java`, `AttendanceRepository.java`

**Functionality**: Salary calculation based on attendance and other factors

---

## Performance Management Module

### `performance.html`
**Location**: `src/main/resources/static/performance/performance.html`

**Related Java Classes**:
- **Controller**: `PerformanceController.java`
- **Service**: `PerformanceService.java`
- **Model**: `PerformanceReview.java`, `Employee.java`
- **Repository**: `PerformanceReviewRepository.java`, `EmployeeRepository.java`

**Functionality**: Performance management overview

### `performance-reviews.html`
**Location**: `src/main/resources/static/performance/performance-reviews.html`

**Related Java Classes**:
- **Controller**: `PerformanceReviewController.java`, `PerformanceController.java`
- **Service**: `PerformanceReviewService.java`, `PerformanceService.java`
- **Model**: `PerformanceReview.java`, `Employee.java`
- **Repository**: `PerformanceReviewRepository.java`, `EmployeeRepository.java`

**Functionality**: Performance review creation and management

### `kpi-tracking.html`
**Location**: `src/main/resources/static/performance/kpi-tracking.html`

**Related Java Classes**:
- **Controller**: `KpiController.java`
- **Service**: `KpiService.java`
- **Model**: `Kpi.java`, `Employee.java`
- **Repository**: `KpiRepository.java`, `EmployeeRepository.java`

**Functionality**: Key Performance Indicator tracking and management

---

## Recruitment Management Module

### `recruitment.html`
**Location**: `src/main/resources/static/recruitment/recruitment.html`

**Related Java Classes**:
- **Controller**: `RecruitmentController.java`
- **Service**: `RecruitmentService.java`
- **Model**: `Job.java`, `Application.java`
- **Repository**: `JobRepository.java`, `ApplicationRepository.java`

**Functionality**: Recruitment process overview

### `job-posting.html`
**Location**: `src/main/resources/static/recruitment/job-posting.html`

**Related Java Classes**:
- **Controller**: `JobController.java`, `RecruitmentController.java`
- **Service**: `JobService.java`, `RecruitmentService.java`
- **Model**: `Job.java`, `Department.java`
- **Repository**: `JobRepository.java`, `DepartmentRepository.java`

**Functionality**: Job posting creation and management

### `application-tracking.html`
**Location**: `src/main/resources/static/recruitment/application-tracking.html`

**Related Java Classes**:
- **Controller**: `ApplicationController.java`
- **Service**: `ApplicationService.java`
- **Model**: `Application.java`, `Job.java`
- **Repository**: `ApplicationRepository.java`, `JobRepository.java`

**Functionality**: Job application tracking and status management

### `interview-scheduling.html`
**Location**: `src/main/resources/static/recruitment/interview-scheduling.html`

**Related Java Classes**:
- **Controller**: `InterviewController.java`
- **Service**: `InterviewService.java`
- **Model**: `Interview.java`, `Application.java`
- **Repository**: `InterviewRepository.java`, `ApplicationRepository.java`

**Functionality**: Interview scheduling and management

### `onboarding-checklist.html`
**Location**: `src/main/resources/static/recruitment/onboarding-checklist.html`

**Related Java Classes**:
- **Controller**: `OnboardingPlanController.java`
- **Service**: `OnboardingPlanService.java`
- **Model**: `OnboardingPlan.java`, `Employee.java`
- **Repository**: `OnboardingPlanRepository.java`, `EmployeeRepository.java`

**Functionality**: New employee onboarding checklist and process management

---

## System Management Module

### `system.html`
**Location**: `src/main/resources/static/system/system.html`

**Related Java Classes**:
- **Controller**: `SystemLogController.java`, `BackupController.java`
- **Service**: `SystemLogService.java`, `BackupService.java`
- **Model**: `SystemLog.java`
- **Repository**: `SystemLogRepository.java`

**Functionality**: System administration and monitoring

### `user-management.html`
**Location**: `src/main/resources/static/system/user-management.html`

**Related Java Classes**:
- **Controller**: `UserManagementController.java`, `RoleController.java`
- **Service**: `AuthService.java`
- **Model**: `User.java`, `Role.java`, `Employee.java`
- **Repository**: `UserRepository.java`, `RoleRepository.java`, `EmployeeRepository.java`

**Functionality**: User account and role management

### `data-backup.html`
**Location**: `src/main/resources/static/system/data-backup.html`

**Related Java Classes**:
- **Controller**: `BackupController.java`
- **Service**: `BackupService.java`
- **Model**: `SystemLog.java`
- **Repository**: `SystemLogRepository.java`

**Functionality**: Database backup and restore operations

---

## Common Backend Components

### Core Models
- `Employee.java` - Central employee entity used across multiple modules
- `User.java` - User authentication and authorization
- `Role.java` - Role-based access control
- `Department.java` - Organizational structure

### Utility Classes
- `Pg111Application.java` - Main Spring Boot application class

### Repository Layer
All repositories extend JPA Repository for database operations and are located in the `repository` package.

### Service Layer
Business logic implementation classes located in the `service` package, providing abstraction between controllers and repositories.

---

## API Endpoints Overview

Most controllers follow REST API conventions:
- **GET** endpoints for data retrieval
- **POST** endpoints for data creation
- **PUT** endpoints for data updates
- **DELETE** endpoints for data deletion

API base paths typically follow the pattern `/api/{resource-name}` (e.g., `/api/employees`, `/api/attendance`).

---

## Notes

1. This mapping is based on the current project structure and naming conventions
2. Some HTML files may interact with multiple controllers for comprehensive functionality
3. All API communications typically use JSON format for data exchange
4. Authentication and authorization are handled centrally through the `AuthController` and related security configurations
5. Cross-cutting concerns like logging and auditing are handled through `SystemLogController` and related services
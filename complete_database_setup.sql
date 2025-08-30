-- =====================================================================================
-- Employee Management System - Complete Database Setup
-- This file contains everything needed to set up the complete database
-- =====================================================================================

-- =====================================================================================
-- SECTION 1: CREATE DATABASE
-- =====================================================================================

-- Create the database if it doesn't exist
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'EmployeeManagementSystem')
BEGIN
    CREATE DATABASE EmployeeManagementSystem;
    PRINT 'Database EmployeeManagementSystem created successfully.';
END
ELSE
BEGIN
    PRINT 'Database EmployeeManagementSystem already exists.';
END
GO

-- Use the database
USE EmployeeManagementSystem;
GO

-- =====================================================================================
-- SECTION 2: CREATE TABLES WITH RELATIONSHIPS
-- =====================================================================================

-- Drop tables in correct order to avoid foreign key conflicts (if they exist)
IF OBJECT_ID('SystemLogs', 'U') IS NOT NULL DROP TABLE SystemLogs;
IF OBJECT_ID('DataBackups', 'U') IS NOT NULL DROP TABLE DataBackups;
IF OBJECT_ID('Documents', 'U') IS NOT NULL DROP TABLE Documents;
IF OBJECT_ID('EmergencyContacts', 'U') IS NOT NULL DROP TABLE EmergencyContacts;
IF OBJECT_ID('InterviewSchedule', 'U') IS NOT NULL DROP TABLE InterviewSchedule;
IF OBJECT_ID('JobApplications', 'U') IS NOT NULL DROP TABLE JobApplications;
IF OBJECT_ID('JobPostings', 'U') IS NOT NULL DROP TABLE JobPostings;
IF OBJECT_ID('KPITracking', 'U') IS NOT NULL DROP TABLE KPITracking;
IF OBJECT_ID('PerformanceReviews', 'U') IS NOT NULL DROP TABLE PerformanceReviews;
IF OBJECT_ID('Payslips', 'U') IS NOT NULL DROP TABLE Payslips;
IF OBJECT_ID('Payroll', 'U') IS NOT NULL DROP TABLE Payroll;
IF OBJECT_ID('EmployeeSalaryStructure', 'U') IS NOT NULL DROP TABLE EmployeeSalaryStructure;
IF OBJECT_ID('SalaryComponents', 'U') IS NOT NULL DROP TABLE SalaryComponents;
IF OBJECT_ID('LeaveBalance', 'U') IS NOT NULL DROP TABLE LeaveBalance;
IF OBJECT_ID('LeaveRequests', 'U') IS NOT NULL DROP TABLE LeaveRequests;
IF OBJECT_ID('LeaveTypes', 'U') IS NOT NULL DROP TABLE LeaveTypes;
IF OBJECT_ID('Attendance', 'U') IS NOT NULL DROP TABLE Attendance;
IF OBJECT_ID('Employees', 'U') IS NOT NULL DROP TABLE Employees;
IF OBJECT_ID('Departments', 'U') IS NOT NULL DROP TABLE Departments;
IF OBJECT_ID('Users', 'U') IS NOT NULL DROP TABLE Users;
IF OBJECT_ID('Roles', 'U') IS NOT NULL DROP TABLE Roles;
GO

-- =====================================================================================
-- 1. ROLES TABLE
-- =====================================================================================
CREATE TABLE Roles (
    RoleID INT IDENTITY(1,1) PRIMARY KEY,
    RoleName NVARCHAR(50) NOT NULL UNIQUE,
    Description NVARCHAR(255),
    Permissions NVARCHAR(MAX), -- JSON string for permissions
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE()
);

-- =====================================================================================
-- 2. USERS TABLE
-- =====================================================================================
CREATE TABLE Users (
    UserID INT IDENTITY(1,1) PRIMARY KEY,
    Username NVARCHAR(50) UNIQUE NOT NULL,
    Email NVARCHAR(100) UNIQUE NOT NULL,
    PasswordHash NVARCHAR(255) NOT NULL,
    RoleID INT NOT NULL,
    IsActive BIT DEFAULT 1,
    LastLogin DATETIME,
    FailedLoginAttempts INT DEFAULT 0,
    AccountLocked BIT DEFAULT 0,
    LockoutTime DATETIME,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    ModifiedDate DATETIME,
    ModifiedBy INT,
    FOREIGN KEY (RoleID) REFERENCES Roles(RoleID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID),
    FOREIGN KEY (ModifiedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 3. DEPARTMENTS TABLE
-- =====================================================================================
CREATE TABLE Departments (
    DepartmentID INT IDENTITY(1,1) PRIMARY KEY,
    DepartmentName NVARCHAR(100) NOT NULL,
    Description NVARCHAR(255),
    ManagerID INT,
    Budget DECIMAL(15,2),
    Location NVARCHAR(100),
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 4. EMPLOYEES TABLE
-- =====================================================================================
CREATE TABLE Employees (
    EmployeeID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeCode NVARCHAR(20) UNIQUE NOT NULL, -- EMP001, EMP002, etc.
    FirstName NVARCHAR(50) NOT NULL,
    LastName NVARCHAR(50) NOT NULL,
    Email NVARCHAR(100) UNIQUE NOT NULL,
    Phone NVARCHAR(20),
    DateOfBirth DATE,
    Gender NVARCHAR(10),
    Address NVARCHAR(500),
    DepartmentID INT NOT NULL,
    Position NVARCHAR(100) NOT NULL,
    ManagerID INT, -- Self-referencing for hierarchy
    EmploymentType NVARCHAR(20), -- Full-time, Part-time, Contract, Intern
    StartDate DATE NOT NULL,
    EndDate DATE,
    BasicSalary DECIMAL(10,2),
    MaritalStatus NVARCHAR(20),
    Nationality NVARCHAR(50),
    IdentificationNumber NVARCHAR(50), -- SSN, National ID, etc.
    EmergencyContactName NVARCHAR(100),
    EmergencyContactPhone NVARCHAR(20),
    IsActive BIT DEFAULT 1,
    UserID INT, -- Link to Users table
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    ModifiedDate DATETIME,
    ModifiedBy INT,
    FOREIGN KEY (DepartmentID) REFERENCES Departments(DepartmentID),
    FOREIGN KEY (ManagerID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (UserID) REFERENCES Users(UserID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID),
    FOREIGN KEY (ModifiedBy) REFERENCES Users(UserID)
);

-- Add manager reference to departments after employees table is created
ALTER TABLE Departments 
ADD FOREIGN KEY (ManagerID) REFERENCES Employees(EmployeeID);

-- =====================================================================================
-- 5. ATTENDANCE TABLE
-- =====================================================================================
CREATE TABLE Attendance (
    AttendanceID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    AttendanceDate DATE NOT NULL,
    CheckInTime TIME,
    CheckOutTime TIME,
    WorkingHours DECIMAL(4,2),
    Status NVARCHAR(20), -- Present, Absent, Late, Half-day, Holiday
    Notes NVARCHAR(255),
    Location NVARCHAR(100), -- Work location/site
    IsOvertimeApproved BIT DEFAULT 0,
    OvertimeHours DECIMAL(4,2) DEFAULT 0,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    ModifiedDate DATETIME,
    ModifiedBy INT,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID),
    FOREIGN KEY (ModifiedBy) REFERENCES Users(UserID),
    UNIQUE(EmployeeID, AttendanceDate)
);

-- =====================================================================================
-- 6. LEAVE TYPES TABLE
-- =====================================================================================
CREATE TABLE LeaveTypes (
    LeaveTypeID INT IDENTITY(1,1) PRIMARY KEY,
    LeaveTypeName NVARCHAR(50) NOT NULL, -- Annual, Sick, Personal, Maternity, etc.
    MaxDaysPerYear INT,
    CarryForward BIT DEFAULT 0, -- Can unused days be carried forward
    RequiresApproval BIT DEFAULT 1,
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE()
);

-- =====================================================================================
-- 7. LEAVE REQUESTS TABLE
-- =====================================================================================
CREATE TABLE LeaveRequests (
    LeaveRequestID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    LeaveTypeID INT NOT NULL,
    StartDate DATE NOT NULL,
    EndDate DATE NOT NULL,
    TotalDays INT NOT NULL,
    Reason NVARCHAR(500),
    Status NVARCHAR(20) DEFAULT 'Pending', -- Pending, Approved, Rejected, Cancelled
    ApprovedBy INT,
    ApprovedDate DATETIME,
    RejectionReason NVARCHAR(255),
    RequestDate DATETIME DEFAULT GETDATE(),
    ModifiedDate DATETIME,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (LeaveTypeID) REFERENCES LeaveTypes(LeaveTypeID),
    FOREIGN KEY (ApprovedBy) REFERENCES Employees(EmployeeID)
);

-- =====================================================================================
-- 8. LEAVE BALANCE TABLE
-- =====================================================================================
CREATE TABLE LeaveBalance (
    LeaveBalanceID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    LeaveTypeID INT NOT NULL,
    Year INT NOT NULL,
    AllocatedDays INT NOT NULL,
    UsedDays INT DEFAULT 0,
    CarriedForwardDays INT DEFAULT 0,
    RemainingDays AS (AllocatedDays + CarriedForwardDays - UsedDays),
    LastUpdated DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (LeaveTypeID) REFERENCES LeaveTypes(LeaveTypeID),
    UNIQUE(EmployeeID, LeaveTypeID, Year)
);

-- =====================================================================================
-- 9. SALARY COMPONENTS TABLE
-- =====================================================================================
CREATE TABLE SalaryComponents (
    ComponentID INT IDENTITY(1,1) PRIMARY KEY,
    ComponentName NVARCHAR(100) NOT NULL, -- Basic Salary, HRA, Transport, Medical, etc.
    ComponentType NVARCHAR(20) NOT NULL, -- Earning, Deduction
    IsPercentage BIT DEFAULT 0,
    IsTaxable BIT DEFAULT 1,
    IsStatutory BIT DEFAULT 0, -- For mandatory deductions like tax, social security
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE()
);

-- =====================================================================================
-- 10. EMPLOYEE SALARY STRUCTURE TABLE
-- =====================================================================================
CREATE TABLE EmployeeSalaryStructure (
    SalaryStructureID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    ComponentID INT NOT NULL,
    Amount DECIMAL(10,2),
    Percentage DECIMAL(5,2),
    EffectiveDate DATE NOT NULL,
    EndDate DATE,
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (ComponentID) REFERENCES SalaryComponents(ComponentID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 11. PAYROLL TABLE
-- =====================================================================================
CREATE TABLE Payroll (
    PayrollID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    PayPeriodMonth INT NOT NULL,
    PayPeriodYear INT NOT NULL,
    WorkingDays INT NOT NULL,
    PresentDays INT NOT NULL,
    GrossSalary DECIMAL(10,2) NOT NULL,
    TotalEarnings DECIMAL(10,2) NOT NULL,
    TotalDeductions DECIMAL(10,2) DEFAULT 0,
    NetSalary DECIMAL(10,2) NOT NULL,
    OvertimeHours DECIMAL(4,2) DEFAULT 0,
    OvertimePay DECIMAL(10,2) DEFAULT 0,
    Bonus DECIMAL(10,2) DEFAULT 0,
    Tax DECIMAL(10,2) DEFAULT 0,
    SocialSecurity DECIMAL(10,2) DEFAULT 0,
    Status NVARCHAR(20) DEFAULT 'Pending', -- Pending, Processed, Paid, Cancelled
    ProcessedDate DATETIME,
    ProcessedBy INT,
    PaidDate DATETIME,
    PaymentMethod NVARCHAR(50), -- Bank Transfer, Cash, Cheque
    CreatedDate DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (ProcessedBy) REFERENCES Users(UserID),
    UNIQUE(EmployeeID, PayPeriodMonth, PayPeriodYear)
);

-- =====================================================================================
-- 12. PAYSLIPS TABLE
-- =====================================================================================
CREATE TABLE Payslips (
    PayslipID INT IDENTITY(1,1) PRIMARY KEY,
    PayrollID INT NOT NULL,
    PayslipNumber NVARCHAR(50) UNIQUE NOT NULL,
    PayslipData NVARCHAR(MAX), -- JSON data for payslip details
    GeneratedDate DATETIME DEFAULT GETDATE(),
    GeneratedBy INT,
    IsEmailSent BIT DEFAULT 0,
    EmailSentDate DATETIME,
    FOREIGN KEY (PayrollID) REFERENCES Payroll(PayrollID),
    FOREIGN KEY (GeneratedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 13. PERFORMANCE REVIEWS TABLE
-- =====================================================================================
CREATE TABLE PerformanceReviews (
    ReviewID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    ReviewerID INT NOT NULL,
    ReviewPeriodStart DATE NOT NULL,
    ReviewPeriodEnd DATE NOT NULL,
    ReviewType NVARCHAR(50), -- Annual, Mid-year, Probation, Project-based
    OverallRating DECIMAL(3,2),
    Goals NVARCHAR(MAX),
    Achievements NVARCHAR(MAX),
    AreasForImprovement NVARCHAR(MAX),
    ManagerComments NVARCHAR(MAX),
    EmployeeComments NVARCHAR(MAX),
    Status NVARCHAR(20) DEFAULT 'Draft', -- Draft, Submitted, Completed, Acknowledged
    DueDate DATE,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CompletedDate DATETIME,
    AcknowledgedDate DATETIME,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (ReviewerID) REFERENCES Employees(EmployeeID)
);

-- =====================================================================================
-- 14. KPI TRACKING TABLE
-- =====================================================================================
CREATE TABLE KPITracking (
    KPIID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    KPIName NVARCHAR(100) NOT NULL,
    KPICategory NVARCHAR(50), -- Sales, Quality, Productivity, etc.
    Target DECIMAL(10,2),
    Actual DECIMAL(10,2),
    Unit NVARCHAR(20), -- %, Numbers, Hours, etc.
    Percentage AS (CASE WHEN Target > 0 THEN (Actual / Target) * 100 ELSE 0 END),
    TrackingMonth INT NOT NULL,
    TrackingYear INT NOT NULL,
    Comments NVARCHAR(255),
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 15. JOB POSTINGS TABLE
-- =====================================================================================
CREATE TABLE JobPostings (
    JobID INT IDENTITY(1,1) PRIMARY KEY,
    JobTitle NVARCHAR(100) NOT NULL,
    JobCode NVARCHAR(20) UNIQUE,
    DepartmentID INT NOT NULL,
    JobDescription NVARCHAR(MAX),
    Requirements NVARCHAR(MAX),
    Qualifications NVARCHAR(MAX),
    Location NVARCHAR(100),
    EmploymentType NVARCHAR(20), -- Full-time, Part-time, Contract
    SalaryRangeMin DECIMAL(10,2),
    SalaryRangeMax DECIMAL(10,2),
    ExperienceRequired NVARCHAR(50),
    NumberOfPositions INT DEFAULT 1,
    PostedDate DATETIME DEFAULT GETDATE(),
    ClosingDate DATE,
    Status NVARCHAR(20) DEFAULT 'Open', -- Open, Closed, On Hold, Cancelled
    PostedBy INT NOT NULL,
    IsInternal BIT DEFAULT 0, -- Internal job posting
    FOREIGN KEY (DepartmentID) REFERENCES Departments(DepartmentID),
    FOREIGN KEY (PostedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 16. JOB APPLICATIONS TABLE
-- =====================================================================================
CREATE TABLE JobApplications (
    ApplicationID INT IDENTITY(1,1) PRIMARY KEY,
    JobID INT NOT NULL,
    ApplicantName NVARCHAR(100) NOT NULL,
    Email NVARCHAR(100) NOT NULL,
    Phone NVARCHAR(20),
    ResumeFile NVARCHAR(255),
    CoverLetter NVARCHAR(MAX),
    Experience NVARCHAR(500),
    Education NVARCHAR(500),
    Skills NVARCHAR(500),
    ExpectedSalary DECIMAL(10,2),
    AvailableStartDate DATE,
    ApplicationDate DATETIME DEFAULT GETDATE(),
    Status NVARCHAR(20) DEFAULT 'Applied', -- Applied, Screening, Interview, Rejected, Hired, Withdrawn
    RejectionReason NVARCHAR(255),
    Notes NVARCHAR(MAX),
    AssignedTo INT, -- HR person handling the application
    FOREIGN KEY (JobID) REFERENCES JobPostings(JobID),
    FOREIGN KEY (AssignedTo) REFERENCES Employees(EmployeeID)
);

-- =====================================================================================
-- 17. INTERVIEW SCHEDULE TABLE
-- =====================================================================================
CREATE TABLE InterviewSchedule (
    InterviewID INT IDENTITY(1,1) PRIMARY KEY,
    ApplicationID INT NOT NULL,
    InterviewRound INT DEFAULT 1, -- 1st round, 2nd round, etc.
    InterviewDate DATETIME NOT NULL,
    InterviewType NVARCHAR(50), -- Phone, Video, In-person, Technical, HR
    InterviewerID INT NOT NULL,
    Duration INT DEFAULT 60, -- Duration in minutes
    Location NVARCHAR(255),
    MeetingLink NVARCHAR(500), -- For video interviews
    Questions NVARCHAR(MAX),
    InterviewerNotes NVARCHAR(MAX),
    Rating DECIMAL(3,2),
    Recommendation NVARCHAR(20), -- Proceed, Reject, Hold
    Status NVARCHAR(20) DEFAULT 'Scheduled', -- Scheduled, Completed, Cancelled, Rescheduled, No-show
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy INT,
    FOREIGN KEY (ApplicationID) REFERENCES JobApplications(ApplicationID),
    FOREIGN KEY (InterviewerID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 18. EMERGENCY CONTACTS TABLE
-- =====================================================================================
CREATE TABLE EmergencyContacts (
    ContactID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    ContactName NVARCHAR(100) NOT NULL,
    Relationship NVARCHAR(50),
    Phone NVARCHAR(20) NOT NULL,
    AlternatePhone NVARCHAR(20),
    Email NVARCHAR(100),
    Address NVARCHAR(500),
    IsPrimary BIT DEFAULT 0,
    CreatedDate DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID)
);

-- =====================================================================================
-- 19. DOCUMENTS TABLE
-- =====================================================================================
CREATE TABLE Documents (
    DocumentID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    DocumentType NVARCHAR(50), -- Resume, Photo, ID Copy, Certificate, Contract
    DocumentCategory NVARCHAR(50), -- Personal, Professional, Legal, Medical
    FileName NVARCHAR(255) NOT NULL,
    OriginalFileName NVARCHAR(255) NOT NULL,
    FilePath NVARCHAR(500) NOT NULL,
    FileSize BIGINT,
    MimeType NVARCHAR(100),
    Description NVARCHAR(255),
    ExpiryDate DATE, -- For documents like passport, license
    IsConfidential BIT DEFAULT 0,
    UploadDate DATETIME DEFAULT GETDATE(),
    UploadedBy INT NOT NULL,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (UploadedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 20. SYSTEM LOGS TABLE
-- =====================================================================================
CREATE TABLE SystemLogs (
    LogID INT IDENTITY(1,1) PRIMARY KEY,
    UserID INT,
    Action NVARCHAR(100) NOT NULL,
    Module NVARCHAR(50), -- Employee, Attendance, Payroll, etc.
    Description NVARCHAR(500),
    IPAddress NVARCHAR(45),
    UserAgent NVARCHAR(500),
    SessionID NVARCHAR(100),
    LogDate DATETIME DEFAULT GETDATE(),
    LogLevel NVARCHAR(20), -- Info, Warning, Error, Critical
    Status NVARCHAR(20), -- Success, Failed, Warning
    ErrorDetails NVARCHAR(MAX),
    FOREIGN KEY (UserID) REFERENCES Users(UserID)
);

-- =====================================================================================
-- 21. DATA BACKUPS TABLE
-- =====================================================================================
CREATE TABLE DataBackups (
    BackupID INT IDENTITY(1,1) PRIMARY KEY,
    BackupName NVARCHAR(100) NOT NULL,
    BackupType NVARCHAR(50), -- Full, Incremental, Differential
    BackupDate DATETIME DEFAULT GETDATE(),
    BackupPath NVARCHAR(500),
    BackupSize BIGINT,
    Duration INT, -- Backup duration in seconds
    Status NVARCHAR(20), -- Success, Failed, In Progress, Cancelled
    ErrorMessage NVARCHAR(MAX),
    RetentionDate DATE, -- When this backup can be deleted
    IsAutomatic BIT DEFAULT 0,
    CreatedBy INT NOT NULL,
    FOREIGN KEY (CreatedBy) REFERENCES Users(UserID)
);

-- =====================================================================================
-- SECTION 3: CREATE INDEXES FOR PERFORMANCE
-- =====================================================================================

-- Attendance indexes
CREATE INDEX IX_Attendance_EmployeeID_Date ON Attendance(EmployeeID, AttendanceDate);
CREATE INDEX IX_Attendance_Date ON Attendance(AttendanceDate);

-- Employee indexes
CREATE INDEX IX_Employee_DepartmentID ON Employees(DepartmentID);
CREATE INDEX IX_Employee_ManagerID ON Employees(ManagerID);
CREATE INDEX IX_Employee_Email ON Employees(Email);
CREATE INDEX IX_Employee_Code ON Employees(EmployeeCode);

-- Leave Request indexes
CREATE INDEX IX_LeaveRequest_EmployeeID ON LeaveRequests(EmployeeID);
CREATE INDEX IX_LeaveRequest_Status ON LeaveRequests(Status);
CREATE INDEX IX_LeaveRequest_Date ON LeaveRequests(StartDate, EndDate);

-- Payroll indexes
CREATE INDEX IX_Payroll_EmployeeID ON Payroll(EmployeeID);
CREATE INDEX IX_Payroll_Period ON Payroll(PayPeriodYear, PayPeriodMonth);
CREATE INDEX IX_Payroll_Status ON Payroll(Status);

-- User indexes
CREATE INDEX IX_User_Username ON Users(Username);
CREATE INDEX IX_User_Email ON Users(Email);
CREATE INDEX IX_User_RoleID ON Users(RoleID);

-- System Logs indexes
CREATE INDEX IX_SystemLogs_UserID ON SystemLogs(UserID);
CREATE INDEX IX_SystemLogs_Date ON SystemLogs(LogDate);
CREATE INDEX IX_SystemLogs_Action ON SystemLogs(Action);

-- =====================================================================================
-- SECTION 4: INSERT INITIAL DATA
-- =====================================================================================

-- Insert Roles
INSERT INTO Roles (RoleName, Description, Permissions) VALUES 
('ADMIN', 'System Administrator with full access', '["FULL_ACCESS"]'),
('HR', 'Human Resources Manager', '["EMPLOYEE_MANAGE", "ATTENDANCE_MANAGE", "LEAVE_MANAGE", "PAYROLL_VIEW"]'),
('EMPLOYEE', 'Regular Employee', '["PROFILE_VIEW", "ATTENDANCE_VIEW", "LEAVE_REQUEST", "PAYSLIP_VIEW"]'),
('FINANCE', 'Finance Team Member', '["PAYROLL_MANAGE", "FINANCE_REPORTS", "EMPLOYEE_SALARY_VIEW"]'),
('MANAGER', 'Department Manager', '["TEAM_MANAGE", "PERFORMANCE_MANAGE", "LEAVE_APPROVE", "ATTENDANCE_VIEW"]'),
('RECRUITMENT', 'Recruitment Specialist', '["JOB_POSTING", "APPLICATION_MANAGE", "INTERVIEW_SCHEDULE"]'),
('IT_ADMIN', 'IT Administrator', '["SYSTEM_MANAGE", "USER_MANAGE", "BACKUP_MANAGE", "LOGS_VIEW"]');

-- Insert Departments
INSERT INTO Departments (DepartmentName, Description, Location) VALUES 
('Information Technology', 'IT and Software Development', 'Building A, Floor 3'),
('Human Resources', 'Human Resources Management', 'Building A, Floor 2'),
('Finance & Accounting', 'Financial Operations', 'Building A, Floor 1'),
('Marketing & Sales', 'Marketing and Sales Operations', 'Building B, Floor 2'),
('Operations', 'Operations Management', 'Building B, Floor 1'),
('Customer Service', 'Customer Support and Service', 'Building C, Floor 1'),
('Research & Development', 'R&D and Innovation', 'Building C, Floor 3'),
('Quality Assurance', 'Quality Control and Testing', 'Building A, Floor 4');

-- Insert Leave Types
INSERT INTO LeaveTypes (LeaveTypeName, MaxDaysPerYear, CarryForward, RequiresApproval) VALUES 
('Annual Leave', 20, 1, 1),
('Sick Leave', 10, 0, 0),
('Personal Leave', 5, 0, 1),
('Maternity Leave', 90, 0, 1),
('Paternity Leave', 15, 0, 1),
('Emergency Leave', 3, 0, 1),
('Study Leave', 10, 0, 1),
('Bereavement Leave', 5, 0, 0);

-- Insert Salary Components
INSERT INTO SalaryComponents (ComponentName, ComponentType, IsPercentage, IsTaxable) VALUES 
('Basic Salary', 'Earning', 0, 1),
('House Rent Allowance', 'Earning', 0, 1),
('Transport Allowance', 'Earning', 0, 1),
('Medical Allowance', 'Earning', 0, 0),
('Performance Bonus', 'Earning', 0, 1),
('Overtime Pay', 'Earning', 0, 1),
('Income Tax', 'Deduction', 1, 0),
('Social Security', 'Deduction', 1, 0),
('Insurance Premium', 'Deduction', 0, 0),
('Loan Deduction', 'Deduction', 0, 0);

-- Create default admin user
INSERT INTO Users (Username, Email, PasswordHash, RoleID) VALUES 
('admin', 'admin@company.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 1); -- Password: password

-- =====================================================================================
-- SECTION 5: VERIFICATION QUERIES
-- =====================================================================================

-- Verify all tables are created
SELECT 
    TABLE_NAME,
    TABLE_TYPE
FROM INFORMATION_SCHEMA.TABLES 
WHERE TABLE_TYPE = 'BASE TABLE'
ORDER BY TABLE_NAME;

-- Show record counts for initial data
SELECT 'Roles' AS TableName, COUNT(*) AS RecordCount FROM Roles
UNION ALL
SELECT 'Departments', COUNT(*) FROM Departments
UNION ALL
SELECT 'LeaveTypes', COUNT(*) FROM LeaveTypes
UNION ALL
SELECT 'SalaryComponents', COUNT(*) FROM SalaryComponents
UNION ALL
SELECT 'Users', COUNT(*) FROM Users;

PRINT 'Database setup completed successfully!';
PRINT 'Total Tables Created: 21';
PRINT 'Initial Data Records Inserted: 30+';

-- =====================================================================================
-- END OF SCRIPT
-- =====================================================================================

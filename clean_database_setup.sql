
-- SECTION 1: CREATE DATABASE
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'EmployeeManagementSystem')
BEGIN
    CREATE DATABASE EmployeeManagementSystem;
END
GO

USE EmployeeManagementSystem;
GO

-- SECTION 2: CREATE TABLES WITH RELATIONSHIPS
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
IF OBJECT_ID('EmployeeDetails', 'U') IS NOT NULL DROP TABLE EmployeeDetails;
GO
-- Generalization: EmployeeDetails table for shared fields
CREATE TABLE EmployeeDetails (
    EmployeeDetailsID INT IDENTITY(1,1) PRIMARY KEY,
    FirstName NVARCHAR(50) NOT NULL,
    LastName NVARCHAR(50) NOT NULL,
    Email NVARCHAR(100) UNIQUE NOT NULL,
    Phone NVARCHAR(20),
    DateOfBirth DATE,
    Gender NVARCHAR(10),
    Address NVARCHAR(500)
);

CREATE TABLE Roles (
    RoleID INT IDENTITY(1,1) PRIMARY KEY,
    RoleName NVARCHAR(50) NOT NULL UNIQUE,
    Description NVARCHAR(255),
    Permissions NVARCHAR(MAX),
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE()
);

CREATE TABLE Users (
    Username NVARCHAR(50) PRIMARY KEY,
    EmployeeDetailsID INT NOT NULL UNIQUE,
    Password NVARCHAR(255) NOT NULL,
    RoleID INT NOT NULL,
    IsActive BIT DEFAULT 1,
    LastLogin DATETIME,
    FailedLoginAttempts INT DEFAULT 0,
    AccountLocked BIT DEFAULT 0,
    LockoutTime DATETIME,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy NVARCHAR(50),
    ModifiedDate DATETIME,
    ModifiedBy NVARCHAR(50),
    FOREIGN KEY (EmployeeDetailsID) REFERENCES EmployeeDetails(EmployeeDetailsID),
    FOREIGN KEY (RoleID) REFERENCES Roles(RoleID)
);

CREATE TABLE Departments (
    DepartmentID INT IDENTITY(1,1) PRIMARY KEY,
    DepartmentName NVARCHAR(100) NOT NULL,
    Description NVARCHAR(255),
    ManagerID INT,
    Budget DECIMAL(15,2),
    Location NVARCHAR(100),
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy NVARCHAR(50),
    FOREIGN KEY (CreatedBy) REFERENCES Users(Username)
);

CREATE TABLE Employees (
    EmployeeID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeDetailsID INT NOT NULL UNIQUE,
    EmployeeCode NVARCHAR(20) UNIQUE,
    DepartmentID INT NOT NULL,
    Position NVARCHAR(100) NOT NULL,
    ManagerID INT,
    EmploymentType NVARCHAR(20),
    StartDate DATE NOT NULL,
    EndDate DATE,
    BasicSalary DECIMAL(10,2),
    MaritalStatus NVARCHAR(20),
    Nationality NVARCHAR(50),
    IdentificationNumber NVARCHAR(50),
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy NVARCHAR(50),
    ModifiedDate DATETIME,
    ModifiedBy NVARCHAR(50),
    FOREIGN KEY (EmployeeDetailsID) REFERENCES EmployeeDetails(EmployeeDetailsID),
    FOREIGN KEY (DepartmentID) REFERENCES Departments(DepartmentID)
);

ALTER TABLE Departments 
ADD FOREIGN KEY (ManagerID) REFERENCES Employees(EmployeeID);

CREATE TABLE Attendance (
    AttendanceID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    AttendanceDate DATE NOT NULL,
    CheckInTime TIME,
    CheckOutTime TIME,
    WorkingHours DECIMAL(4,2),
    Status NVARCHAR(20),
    Notes NVARCHAR(255),
    Location NVARCHAR(100),
    IsOvertimeApproved BIT DEFAULT 0,
    OvertimeHours DECIMAL(4,2) DEFAULT 0,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy NVARCHAR(50),
    ModifiedDate DATETIME,
    ModifiedBy NVARCHAR(50),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(Username),
    FOREIGN KEY (ModifiedBy) REFERENCES Users(Username),
    UNIQUE(EmployeeID, AttendanceDate)
);

CREATE TABLE LeaveTypes (
    LeaveTypeID INT IDENTITY(1,1) PRIMARY KEY,
    LeaveTypeName NVARCHAR(50) NOT NULL,
    MaxDaysPerYear INT,
    CarryForward BIT DEFAULT 0,
    RequiresApproval BIT DEFAULT 1,
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE()
);

CREATE TABLE LeaveRequests (
    LeaveRequestID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    LeaveTypeID INT NOT NULL,
    StartDate DATE NOT NULL,
    EndDate DATE NOT NULL,
    TotalDays INT NOT NULL,
    Reason NVARCHAR(500),
    Status NVARCHAR(20) DEFAULT 'Pending',
    ApprovedBy INT,
    ApprovedDate DATETIME,
    RejectionReason NVARCHAR(255),
    RequestDate DATETIME DEFAULT GETDATE(),
    ModifiedDate DATETIME,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (LeaveTypeID) REFERENCES LeaveTypes(LeaveTypeID),
    FOREIGN KEY (ApprovedBy) REFERENCES Employees(EmployeeID)
);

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

CREATE TABLE SalaryComponents (
    ComponentID INT IDENTITY(1,1) PRIMARY KEY,
    ComponentName NVARCHAR(100) NOT NULL,
    ComponentType NVARCHAR(20) NOT NULL,
    IsPercentage BIT DEFAULT 0,
    IsTaxable BIT DEFAULT 1,
    IsStatutory BIT DEFAULT 0,
    IsActive BIT DEFAULT 1,
    CreatedDate DATETIME DEFAULT GETDATE()
);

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
    CreatedBy NVARCHAR(50),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (ComponentID) REFERENCES SalaryComponents(ComponentID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(Username)
);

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
    Status NVARCHAR(20) DEFAULT 'Pending',
    ProcessedDate DATETIME,
    ProcessedBy NVARCHAR(50),
    PaidDate DATETIME,
    PaymentMethod NVARCHAR(50),
    CreatedDate DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (ProcessedBy) REFERENCES Users(Username),
    UNIQUE(EmployeeID, PayPeriodMonth, PayPeriodYear)
);

CREATE TABLE Payslips (
    PayslipID INT IDENTITY(1,1) PRIMARY KEY,
    PayrollID INT NOT NULL,
    PayslipNumber NVARCHAR(50) UNIQUE NOT NULL,
    PayslipData NVARCHAR(MAX),
    GeneratedDate DATETIME DEFAULT GETDATE(),
    GeneratedBy NVARCHAR(50),
    IsEmailSent BIT DEFAULT 0,
    EmailSentDate DATETIME,
    FOREIGN KEY (PayrollID) REFERENCES Payroll(PayrollID),
    FOREIGN KEY (GeneratedBy) REFERENCES Users(Username)
);

CREATE TABLE PerformanceReviews (
    ReviewID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    ReviewerID INT NOT NULL,
    ReviewPeriodStart DATE NOT NULL,
    ReviewPeriodEnd DATE NOT NULL,
    ReviewType NVARCHAR(50),
    OverallRating DECIMAL(3,2),
    Goals NVARCHAR(MAX),
    Achievements NVARCHAR(MAX),
    AreasForImprovement NVARCHAR(MAX),
    ManagerComments NVARCHAR(MAX),
    EmployeeComments NVARCHAR(MAX),
    Status NVARCHAR(20) DEFAULT 'Draft',
    DueDate DATE,
    CreatedDate DATETIME DEFAULT GETDATE(),
    CompletedDate DATETIME,
    AcknowledgedDate DATETIME,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (ReviewerID) REFERENCES Employees(EmployeeID)
);

CREATE TABLE KPITracking (
    KPIID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    KPIName NVARCHAR(100) NOT NULL,
    KPICategory NVARCHAR(50),
    Target DECIMAL(10,2),
    Actual DECIMAL(10,2),
    Unit NVARCHAR(20),
    Percentage AS (CASE WHEN Target > 0 THEN (Actual / Target) * 100 ELSE 0 END),
    TrackingMonth INT NOT NULL,
    TrackingYear INT NOT NULL,
    Comments NVARCHAR(255),
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy NVARCHAR(50),
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(Username)
);

CREATE TABLE JobPostings (
    JobID INT IDENTITY(1,1) PRIMARY KEY,
    JobTitle NVARCHAR(100) NOT NULL,
    JobCode NVARCHAR(20) UNIQUE,
    DepartmentID INT NOT NULL,
    JobDescription NVARCHAR(MAX),
    Requirements NVARCHAR(MAX),
    Qualifications NVARCHAR(MAX),
    Location NVARCHAR(100),
    EmploymentType NVARCHAR(20),
    SalaryRangeMin DECIMAL(10,2),
    SalaryRangeMax DECIMAL(10,2),
    ExperienceRequired NVARCHAR(50),
    NumberOfPositions INT DEFAULT 1,
    PostedDate DATETIME DEFAULT GETDATE(),
    ClosingDate DATE,
    Status NVARCHAR(20) DEFAULT 'Open',
    PostedBy NVARCHAR(50) NOT NULL,
    IsInternal BIT DEFAULT 0,
    FOREIGN KEY (DepartmentID) REFERENCES Departments(DepartmentID),
    FOREIGN KEY (PostedBy) REFERENCES Users(Username)
);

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
    Status NVARCHAR(20) DEFAULT 'Applied',
    RejectionReason NVARCHAR(255),
    Notes NVARCHAR(MAX),
    AssignedTo INT,
    FOREIGN KEY (JobID) REFERENCES JobPostings(JobID),
    FOREIGN KEY (AssignedTo) REFERENCES Employees(EmployeeID)
);

CREATE TABLE InterviewSchedule (
    InterviewID INT IDENTITY(1,1) PRIMARY KEY,
    ApplicationID INT NOT NULL,
    InterviewRound INT DEFAULT 1,
    InterviewDate DATETIME NOT NULL,
    InterviewType NVARCHAR(50),
    InterviewerID INT NOT NULL,
    Duration INT DEFAULT 60,
    Location NVARCHAR(255),
    MeetingLink NVARCHAR(500),
    Questions NVARCHAR(MAX),
    InterviewerNotes NVARCHAR(MAX),
    Rating DECIMAL(3,2),
    Recommendation NVARCHAR(20),
    Status NVARCHAR(20) DEFAULT 'Scheduled',
    CreatedDate DATETIME DEFAULT GETDATE(),
    CreatedBy NVARCHAR(50),
    FOREIGN KEY (ApplicationID) REFERENCES JobApplications(ApplicationID),
    FOREIGN KEY (InterviewerID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (CreatedBy) REFERENCES Users(Username)
);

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

CREATE TABLE Documents (
    DocumentID INT IDENTITY(1,1) PRIMARY KEY,
    EmployeeID INT NOT NULL,
    DocumentType NVARCHAR(50),
    DocumentCategory NVARCHAR(50),
    FileName NVARCHAR(255) NOT NULL,
    OriginalFileName NVARCHAR(255) NOT NULL,
    FilePath NVARCHAR(500) NOT NULL,
    FileSize BIGINT,
    MimeType NVARCHAR(100),
    Description NVARCHAR(255),
    ExpiryDate DATE,
    IsConfidential BIT DEFAULT 0,
    UploadDate DATETIME DEFAULT GETDATE(),
    UploadedBy NVARCHAR(50) NOT NULL,
    FOREIGN KEY (EmployeeID) REFERENCES Employees(EmployeeID),
    FOREIGN KEY (UploadedBy) REFERENCES Users(Username)
);

CREATE TABLE SystemLogs (
    LogID INT IDENTITY(1,1) PRIMARY KEY,
    Username NVARCHAR(50),
    Action NVARCHAR(100) NOT NULL,
    Module NVARCHAR(50),
    Description NVARCHAR(500),
    IPAddress NVARCHAR(45),
    UserAgent NVARCHAR(500),
    SessionID NVARCHAR(100),
    LogDate DATETIME DEFAULT GETDATE(),
    LogLevel NVARCHAR(20),
    Status NVARCHAR(20),
    ErrorDetails NVARCHAR(MAX),
    FOREIGN KEY (Username) REFERENCES Users(Username)
);

CREATE TABLE DataBackups (
    BackupID INT IDENTITY(1,1) PRIMARY KEY,
    BackupName NVARCHAR(100) NOT NULL,
    BackupType NVARCHAR(50),
    BackupDate DATETIME DEFAULT GETDATE(),
    BackupPath NVARCHAR(500),
    BackupSize BIGINT,
    Duration INT,
    Status NVARCHAR(20),
    ErrorMessage NVARCHAR(MAX),
    RetentionDate DATE,
    IsAutomatic BIT DEFAULT 0,
    CreatedBy NVARCHAR(50) NOT NULL,
    FOREIGN KEY (CreatedBy) REFERENCES Users(Username)
);

CREATE INDEX IX_Attendance_EmployeeID_Date ON Attendance(EmployeeID, AttendanceDate);
CREATE INDEX IX_Attendance_Date ON Attendance(AttendanceDate);
CREATE INDEX IX_Employee_DepartmentID ON Employees(DepartmentID);
CREATE INDEX IX_Employee_ManagerID ON Employees(ManagerID);
CREATE INDEX IX_EmployeeDetails_Email ON EmployeeDetails(Email);
CREATE INDEX IX_Employee_Code ON Employees(EmployeeCode);
CREATE INDEX IX_LeaveRequest_EmployeeID ON LeaveRequests(EmployeeID);
CREATE INDEX IX_LeaveRequest_Status ON LeaveRequests(Status);
CREATE INDEX IX_LeaveRequest_Date ON LeaveRequests(StartDate, EndDate);
CREATE INDEX IX_Payroll_EmployeeID ON Payroll(EmployeeID);
CREATE INDEX IX_Payroll_Period ON Payroll(PayPeriodYear, PayPeriodMonth);
CREATE INDEX IX_Payroll_Status ON Payroll(Status);
CREATE INDEX IX_User_Username ON Users(Username);
CREATE INDEX IX_User_EmployeeDetailsID ON Users(EmployeeDetailsID);
CREATE INDEX IX_User_RoleID ON Users(RoleID);
CREATE INDEX IX_SystemLogs_Username ON SystemLogs(Username);
CREATE INDEX IX_SystemLogs_Date ON SystemLogs(LogDate);
CREATE INDEX IX_SystemLogs_Action ON SystemLogs(Action);

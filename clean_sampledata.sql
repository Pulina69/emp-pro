-- CLEAN COMPREHENSIVE SAMPLE DATA FOR EMPLOYEE MANAGEMENT SYSTEM
-- This script safely clears existing data and creates fresh sample data
-- Compatible with the corrected clean_database_setup.sql schema

USE EmployeeManagementSystem;
GO

-- SECTION 1: CLEAR EXISTING DATA IN PROPER ORDER (Foreign Key Dependencies)
PRINT 'Clearing existing data...';

-- Disable foreign key checks temporarily
EXEC sp_MSforeachtable 'ALTER TABLE ? NOCHECK CONSTRAINT all';

-- Clear data in any order now that constraints are disabled
DELETE FROM SystemLogs;
DELETE FROM DataBackups;
DELETE FROM Documents;
DELETE FROM EmergencyContacts;
DELETE FROM InterviewSchedule;
DELETE FROM JobApplications;
DELETE FROM JobPostings;
DELETE FROM KPITracking;
DELETE FROM PerformanceReviews;
DELETE FROM Payslips;
DELETE FROM Payroll;
DELETE FROM EmployeeSalaryStructure;
DELETE FROM LeaveRequests;
DELETE FROM LeaveBalance;
DELETE FROM Attendance;
DELETE FROM Users;
DELETE FROM Employees;
DELETE FROM Departments;
DELETE FROM LeaveTypes;
DELETE FROM SalaryComponents;
DELETE FROM Roles;
DELETE FROM EmployeeDetails;

-- Re-enable foreign key checks
EXEC sp_MSforeachtable 'ALTER TABLE ? WITH CHECK CHECK CONSTRAINT all';

-- Reset identity seeds
DBCC CHECKIDENT ('EmployeeDetails', RESEED, 0);
DBCC CHECKIDENT ('Roles', RESEED, 0);
DBCC CHECKIDENT ('Departments', RESEED, 0);
DBCC CHECKIDENT ('Employees', RESEED, 0);
DBCC CHECKIDENT ('Attendance', RESEED, 0);
DBCC CHECKIDENT ('LeaveTypes', RESEED, 0);
DBCC CHECKIDENT ('LeaveRequests', RESEED, 0);
DBCC CHECKIDENT ('LeaveBalance', RESEED, 0);
DBCC CHECKIDENT ('SalaryComponents', RESEED, 0);
DBCC CHECKIDENT ('EmployeeSalaryStructure', RESEED, 0);
DBCC CHECKIDENT ('Payroll', RESEED, 0);
DBCC CHECKIDENT ('Payslips', RESEED, 0);
DBCC CHECKIDENT ('PerformanceReviews', RESEED, 0);
DBCC CHECKIDENT ('KPITracking', RESEED, 0);
DBCC CHECKIDENT ('JobPostings', RESEED, 0);
DBCC CHECKIDENT ('JobApplications', RESEED, 0);
DBCC CHECKIDENT ('InterviewSchedule', RESEED, 0);
DBCC CHECKIDENT ('EmergencyContacts', RESEED, 0);
DBCC CHECKIDENT ('Documents', RESEED, 0);
DBCC CHECKIDENT ('SystemLogs', RESEED, 0);
DBCC CHECKIDENT ('DataBackups', RESEED, 0);

PRINT 'Data cleared successfully. Starting fresh data insertion...';
GO

-- SECTION 2: INSERT EMPLOYEE DETAILS
INSERT INTO EmployeeDetails (FirstName, LastName, Email, Phone, DateOfBirth, Gender, Address) VALUES
('John', 'Smith', 'john.smith@company.com', '+1-555-0101', '1985-03-15', 'Male', '123 Main St, New York, NY 10001'),
('Sarah', 'Johnson', 'sarah.johnson@company.com', '+1-555-0102', '1990-07-22', 'Female', '456 Oak Ave, Los Angeles, CA 90210'),
('Robert', 'Anderson', 'robert.anderson@company.com', '+1-555-0103', '1980-12-05', 'Male', '147 Maple Ave, San Antonio, TX 78201'),
('Michael', 'Brown', 'michael.brown@company.com', '+1-555-0104', '1982-11-08', 'Male', '789 Pine Rd, Chicago, IL 60601'),
('Lisa', 'Taylor', 'lisa.taylor@company.com', '+1-555-0105', '1991-04-25', 'Female', '258 Spruce St, San Diego, CA 92101'),
('James', 'Thomas', 'james.thomas@company.com', '+1-555-0106', '1984-08-14', 'Male', '369 Walnut Rd, Dallas, TX 75201'),
('Emily', 'Davis', 'emily.davis@company.com', '+1-555-0107', '1988-05-12', 'Female', '321 Elm St, Houston, TX 77001'),
('Amanda', 'Jackson', 'amanda.jackson@company.com', '+1-555-0108', '1989-01-07', 'Female', '741 Hickory Ln, San Jose, CA 95101'),
('David', 'Wilson', 'david.wilson@company.com', '+1-555-0109', '1987-09-30', 'Male', '654 Cedar Ln, Phoenix, AZ 85001'),
('Jessica', 'Martinez', 'jessica.martinez@company.com', '+1-555-0110', '1992-02-18', 'Female', '987 Birch Dr, Philadelphia, PA 19101'),
('Mark', 'Garcia', 'mark.garcia@company.com', '+1-555-0111', '1986-06-10', 'Male', '147 Pine St, Houston, TX 77002'),
('Jennifer', 'Rodriguez', 'jennifer.rodriguez@company.com', '+1-555-0112', '1993-09-03', 'Female', '258 Oak Dr, Miami, FL 33101'),
('Christopher', 'Martinez', 'chris.martinez@company.com', '+1-555-0113', '1981-01-20', 'Male', '369 Maple Ln, Denver, CO 80201'),
('Michelle', 'Hernandez', 'michelle.hernandez@company.com', '+1-555-0114', '1994-11-15', 'Female', '741 Cedar Ave, Seattle, WA 98101'),
('Kevin', 'Lopez', 'kevin.lopez@company.com', '+1-555-0115', '1983-04-08', 'Male', '852 Elm Rd, Boston, MA 02101');

-- SECTION 3: INSERT ROLES
INSERT INTO Roles (RoleName, Description, Permissions, IsActive) VALUES
('Admin', 'System Administrator with full access', 'ALL_PERMISSIONS,USER_MANAGEMENT,SYSTEM_SETTINGS,DATABASE_ACCESS', 1),
('IT', 'Information Technology department staff', 'SYSTEM_MONITORING,TECHNICAL_SUPPORT,SOFTWARE_MANAGEMENT', 1),
('HR', 'Human Resources department staff', 'EMPLOYEE_MANAGEMENT,RECRUITMENT_VIEW,ATTENDANCE_MANAGEMENT,LEAVE_MANAGEMENT', 1),
('Management', 'Management level access across departments', 'DEPARTMENT_OVERSIGHT,REPORTING,BUDGET_VIEW,TEAM_MANAGEMENT', 1),
('Finance', 'Finance department staff', 'PAYROLL_MANAGEMENT,BUDGET_MANAGEMENT,FINANCIAL_REPORTS,EXPENSE_MANAGEMENT', 1),
('Recruitment', 'Recruitment specialists', 'RECRUITMENT_FULL,JOB_POSTING,CANDIDATE_MANAGEMENT,INTERVIEW_SCHEDULING', 1),
('Employee', 'Standard employee access', 'SELF_VIEW,ATTENDANCE_SELF,LEAVE_REQUEST,PROFILE_UPDATE', 1);

-- SECTION 4: INSERT DEPARTMENTS
INSERT INTO Departments (DepartmentName, Description, Budget, Location, IsActive) VALUES
('Human Resources', 'Employee relations, recruitment, and HR operations', 500000.00, 'Building A, Floor 2', 1),
('Information Technology', 'Software development, IT support, and infrastructure', 1200000.00, 'Building B, Floor 3', 1),
('Finance', 'Financial planning, accounting, and budgeting', 800000.00, 'Building A, Floor 1', 1),
('Sales', 'Customer acquisition and revenue generation', 900000.00, 'Building C, Floor 1', 1),
('Marketing', 'Brand management and marketing campaigns', 600000.00, 'Building C, Floor 2', 1);

-- SECTION 5: INSERT EMPLOYEES
INSERT INTO Employees (EmployeeDetailsID, EmployeeCode, DepartmentID, Position, EmploymentType, StartDate, BasicSalary, MaritalStatus, Nationality, IdentificationNumber, IsActive) VALUES
(1, 'EMP001', 2, 'System Administrator', 'Full-time', '2018-01-15', 95000.00, 'Married', 'American', 'SSN-123-45-6789', 1),
(2, 'EMP002', 1, 'HR Manager', 'Full-time', '2019-03-01', 75000.00, 'Single', 'American', 'SSN-234-56-7890', 1),
(3, 'EMP003', 1, 'HR Assistant', 'Full-time', '2020-06-15', 45000.00, 'Married', 'American', 'SSN-345-67-8901', 1),
(4, 'EMP004', 2, 'IT Manager', 'Full-time', '2018-09-01', 85000.00, 'Married', 'American', 'SSN-456-78-9012', 1),
(5, 'EMP005', 2, 'Senior Developer', 'Full-time', '2019-11-01', 70000.00, 'Single', 'American', 'SSN-567-89-0123', 1),
(6, 'EMP006', 2, 'Full Stack Developer', 'Full-time', '2020-08-15', 65000.00, 'Single', 'American', 'SSN-678-90-1234', 1),
(7, 'EMP007', 3, 'Finance Manager', 'Full-time', '2018-05-20', 80000.00, 'Married', 'American', 'SSN-789-01-2345', 1),
(8, 'EMP008', 3, 'Senior Accountant', 'Full-time', '2019-07-10', 55000.00, 'Single', 'American', 'SSN-890-12-3456', 1),
(9, 'EMP009', 4, 'Sales Manager', 'Full-time', '2019-02-01', 70000.00, 'Married', 'American', 'SSN-901-23-4567', 1),
(10, 'EMP010', 4, 'Sales Representative', 'Full-time', '2021-01-15', 50000.00, 'Single', 'American', 'SSN-012-34-5678', 1),
(11, 'EMP011', 2, 'Junior Developer', 'Full-time', '2021-06-01', 55000.00, 'Single', 'American', 'SSN-112-23-3456', 1),
(12, 'EMP012', 4, 'Sales Representative', 'Full-time', '2021-08-15', 48000.00, 'Married', 'American', 'SSN-213-34-4567', 1),
(13, 'EMP013', 3, 'Junior Accountant', 'Full-time', '2022-03-01', 42000.00, 'Single', 'American', 'SSN-314-45-5678', 1),
(14, 'EMP014', 5, 'Marketing Specialist', 'Full-time', '2022-05-10', 52000.00, 'Single', 'American', 'SSN-415-56-6789', 1),
(15, 'EMP015', 2, 'DevOps Engineer', 'Full-time', '2022-01-20', 68000.00, 'Married', 'American', 'SSN-516-67-7890', 1);

-- SECTION 6: INSERT USERS
INSERT INTO Users (Username, EmployeeDetailsID, Password, RoleID, IsActive) VALUES
('admin', 1, 'admin123', 1, 1),              -- Admin role
('hr.manager', 2, 'hr2024!', 3, 1),          -- HR role
('hr.assistant', 3, 'assist123', 3, 1),      -- HR role
('it.manager', 4, 'itboss123', 2, 1),        -- IT role
('dev.senior', 5, 'developer1', 2, 1),       -- IT role
('dev.fullstack', 6, 'fullstack99', 2, 1),   -- IT role
('finance.manager', 7, 'finance2024', 5, 1), -- Finance role
('accountant', 8, 'account123', 5, 1),        -- Finance role
('sales.manager', 9, 'sales2024!', 4, 1),    -- Management role
('sales.rep', 10, 'salesrep1', 7, 1),        -- Employee role
('dev.junior', 11, 'junior123', 2, 1),       -- IT role
('sales.rep2', 12, 'salesrep2', 7, 1),       -- Employee role
('accountant.jr', 13, 'junior456', 5, 1),    -- Finance role
('marketing', 14, 'marketing1', 7, 1),        -- Employee role
('devops', 15, 'devops123', 2, 1);           -- IT role

-- SECTION 7: UPDATE DEPARTMENT MANAGERS
UPDATE Departments SET ManagerID = 2 WHERE DepartmentID = 1; -- HR Manager
UPDATE Departments SET ManagerID = 4 WHERE DepartmentID = 2; -- IT Manager  
UPDATE Departments SET ManagerID = 7 WHERE DepartmentID = 3; -- Finance Manager
UPDATE Departments SET ManagerID = 9 WHERE DepartmentID = 4; -- Sales Manager
UPDATE Departments SET ManagerID = 14 WHERE DepartmentID = 5; -- Marketing Manager

-- SECTION 8: UPDATE EMPLOYEE HIERARCHY
UPDATE Employees SET ManagerID = 2 WHERE EmployeeID = 3; -- HR Assistant reports to HR Manager
UPDATE Employees SET ManagerID = 4 WHERE EmployeeID IN (5, 6, 11, 15); -- Developers report to IT Manager
UPDATE Employees SET ManagerID = 7 WHERE EmployeeID IN (8, 13); -- Accountants report to Finance Manager
UPDATE Employees SET ManagerID = 9 WHERE EmployeeID IN (10, 12); -- Sales Reps report to Sales Manager

-- SECTION 9: INSERT LEAVE TYPES
INSERT INTO LeaveTypes (LeaveTypeName, MaxDaysPerYear, CarryForward, RequiresApproval, IsActive) VALUES
('Annual Leave', 25, 1, 1, 1),
('Sick Leave', 10, 0, 0, 1),
('Personal Leave', 5, 0, 1, 1),
('Emergency Leave', 3, 0, 1, 1),
('Maternity Leave', 90, 0, 1, 1),
('Paternity Leave', 14, 0, 1, 1);

-- SECTION 10: INSERT LEAVE BALANCE
INSERT INTO LeaveBalance (EmployeeID, LeaveTypeID, Year, AllocatedDays, UsedDays, CarriedForwardDays)
SELECT 
    e.EmployeeID,
    lt.LeaveTypeID,
    YEAR(GETDATE()) as Year,
    lt.MaxDaysPerYear,
    CASE lt.LeaveTypeName
        WHEN 'Annual Leave' THEN ABS(CHECKSUM(NEWID())) % 6
        WHEN 'Sick Leave' THEN ABS(CHECKSUM(NEWID())) % 3
        ELSE 0
    END as UsedDays,
    CASE WHEN lt.CarryForward = 1 THEN ABS(CHECKSUM(NEWID())) % 5 ELSE 0 END as CarriedForwardDays
FROM Employees e
CROSS JOIN LeaveTypes lt
WHERE e.IsActive = 1 AND lt.IsActive = 1;

-- SECTION 11: INSERT SALARY COMPONENTS
INSERT INTO SalaryComponents (ComponentName, ComponentType, IsPercentage, IsTaxable, IsStatutory, IsActive) VALUES
('Basic Salary', 'Earning', 0, 1, 0, 1),
('House Rent Allowance', 'Earning', 1, 1, 0, 1),
('Transport Allowance', 'Earning', 0, 1, 0, 1),
('Medical Allowance', 'Earning', 0, 1, 0, 1),
('Performance Bonus', 'Earning', 1, 1, 0, 1),
('Federal Tax', 'Deduction', 1, 0, 1, 1),
('State Tax', 'Deduction', 1, 0, 1, 1),
('Health Insurance', 'Deduction', 0, 0, 0, 1),
('Retirement Fund', 'Deduction', 1, 0, 1, 1);

-- SECTION 12: INSERT EMPLOYEE SALARY STRUCTURE
INSERT INTO EmployeeSalaryStructure (EmployeeID, ComponentID, Amount, EffectiveDate, IsActive)
SELECT 
    e.EmployeeID,
    sc.ComponentID,
    CASE 
        WHEN sc.ComponentName = 'Basic Salary' THEN e.BasicSalary
        WHEN sc.ComponentName = 'House Rent Allowance' THEN e.BasicSalary * 0.30
        WHEN sc.ComponentName = 'Transport Allowance' THEN 500.00
        WHEN sc.ComponentName = 'Medical Allowance' THEN 200.00
        WHEN sc.ComponentName = 'Performance Bonus' THEN e.BasicSalary * 0.10
        WHEN sc.ComponentName = 'Federal Tax' THEN e.BasicSalary * 0.22
        WHEN sc.ComponentName = 'State Tax' THEN e.BasicSalary * 0.05
        WHEN sc.ComponentName = 'Health Insurance' THEN 150.00
        WHEN sc.ComponentName = 'Retirement Fund' THEN e.BasicSalary * 0.06
    END as Amount,
    DATEADD(MONTH, -1, GETDATE()) as EffectiveDate,
    1 as IsActive
FROM Employees e
CROSS JOIN SalaryComponents sc
WHERE e.IsActive = 1 AND sc.IsActive = 1;

-- SECTION 13: INSERT EMERGENCY CONTACTS
INSERT INTO EmergencyContacts (EmployeeID, ContactName, Relationship, Phone, Email, IsPrimary) VALUES
(1, 'Jane Smith', 'Spouse', '+1-555-1001', 'jane.smith@email.com', 1),
(2, 'Michael Johnson', 'Brother', '+1-555-1002', 'michael.johnson@email.com', 1),
(3, 'Patricia Anderson', 'Spouse', '+1-555-1003', 'patricia.anderson@email.com', 1),
(4, 'Lisa Brown', 'Spouse', '+1-555-1004', 'lisa.brown@email.com', 1),
(5, 'Mark Taylor', 'Father', '+1-555-1005', 'mark.taylor@email.com', 1),
(6, 'Susan Thomas', 'Mother', '+1-555-1006', 'susan.thomas@email.com', 1),
(7, 'Robert Davis', 'Spouse', '+1-555-1007', 'robert.davis@email.com', 1),
(8, 'James Jackson', 'Brother', '+1-555-1008', 'james.jackson@email.com', 1),
(9, 'Maria Wilson', 'Spouse', '+1-555-1009', 'maria.wilson@email.com', 1),
(10, 'Carlos Martinez', 'Father', '+1-555-1010', 'carlos.martinez@email.com', 1),
(11, 'Ana Garcia', 'Mother', '+1-555-1011', 'ana.garcia@email.com', 1),
(12, 'Pedro Rodriguez', 'Spouse', '+1-555-1012', 'pedro.rodriguez@email.com', 1),
(13, 'Sofia Martinez', 'Sister', '+1-555-1013', 'sofia.martinez@email.com', 1),
(14, 'Luis Hernandez', 'Father', '+1-555-1014', 'luis.hernandez@email.com', 1),
(15, 'Carmen Lopez', 'Spouse', '+1-555-1015', 'carmen.lopez@email.com', 1);

-- SECTION 14: INSERT SAMPLE ATTENDANCE (Last 10 working days)
DECLARE @StartDate DATE = DATEADD(DAY, -15, GETDATE());
DECLARE @EndDate DATE = DATEADD(DAY, -1, GETDATE());
DECLARE @CurrentDate DATE = @StartDate;
DECLARE @EmployeeID INT;

WHILE @CurrentDate <= @EndDate
BEGIN
    IF DATEPART(WEEKDAY, @CurrentDate) NOT IN (1, 7) -- Skip weekends
    BEGIN
        SET @EmployeeID = 1;
        WHILE @EmployeeID <= 15
        BEGIN
            INSERT INTO Attendance (EmployeeID, AttendanceDate, CheckInTime, CheckOutTime, WorkingHours, Status, Location)
            VALUES (
                @EmployeeID, 
                @CurrentDate, 
                CASE 
                    WHEN ABS(CHECKSUM(NEWID())) % 10 = 0 THEN NULL -- 10% absent
                    ELSE DATEADD(MINUTE, ABS(CHECKSUM(NEWID())) % 60, '08:30:00')
                END,
                CASE 
                    WHEN ABS(CHECKSUM(NEWID())) % 10 = 0 THEN NULL -- 10% absent
                    ELSE DATEADD(MINUTE, ABS(CHECKSUM(NEWID())) % 90, '17:00:00')
                END,
                CASE 
                    WHEN ABS(CHECKSUM(NEWID())) % 10 = 0 THEN 0 -- Absent
                    ELSE 8.0 + (ABS(CHECKSUM(NEWID())) % 3) * 0.5 -- 8.0 to 9.0 hours
                END,
                CASE 
                    WHEN ABS(CHECKSUM(NEWID())) % 10 = 0 THEN 'Absent'
                    WHEN ABS(CHECKSUM(NEWID())) % 20 = 0 THEN 'Late'
                    ELSE 'Present'
                END,
                'Office'
            );
            SET @EmployeeID = @EmployeeID + 1;
        END
    END
    SET @CurrentDate = DATEADD(DAY, 1, @CurrentDate);
END

-- SECTION 15: INSERT SAMPLE LEAVE REQUESTS
INSERT INTO LeaveRequests (EmployeeID, LeaveTypeID, StartDate, EndDate, TotalDays, Reason, Status, RequestDate, ApprovedBy) VALUES
(2, 1, DATEADD(DAY, 15, GETDATE()), DATEADD(DAY, 19, GETDATE()), 5, 'Family vacation', 'Pending', GETDATE(), NULL),
(5, 1, DATEADD(DAY, 7, GETDATE()), DATEADD(DAY, 11, GETDATE()), 5, 'Personal travel', 'Approved', DATEADD(DAY, -2, GETDATE()), 4),
(8, 2, DATEADD(DAY, 1, GETDATE()), DATEADD(DAY, 2, GETDATE()), 2, 'Medical appointment', 'Approved', DATEADD(DAY, -1, GETDATE()), 7),
(10, 1, DATEADD(DAY, 20, GETDATE()), DATEADD(DAY, 24, GETDATE()), 5, 'Wedding ceremony', 'Pending', GETDATE(), NULL),
(6, 3, DATEADD(DAY, 3, GETDATE()), DATEADD(DAY, 3, GETDATE()), 1, 'Personal matters', 'Approved', DATEADD(DAY, -3, GETDATE()), 4),
(11, 2, DATEADD(DAY, -5, GETDATE()), DATEADD(DAY, -4, GETDATE()), 2, 'Flu symptoms', 'Approved', DATEADD(DAY, -6, GETDATE()), 4),
(12, 1, DATEADD(DAY, 30, GETDATE()), DATEADD(DAY, 32, GETDATE()), 3, 'Family event', 'Pending', GETDATE(), NULL);

-- SECTION 16: INSERT PAYROLL DATA
INSERT INTO Payroll (EmployeeID, PayPeriodMonth, PayPeriodYear, WorkingDays, PresentDays, GrossSalary, TotalEarnings, TotalDeductions, NetSalary, Status, PaymentMethod)
SELECT 
    e.EmployeeID,
    MONTH(EOMONTH(GETDATE(), -1)) as PayPeriodMonth,
    YEAR(EOMONTH(GETDATE(), -1)) as PayPeriodYear,
    22 as WorkingDays,
    21 as PresentDays,
    e.BasicSalary as GrossSalary,
    e.BasicSalary + (e.BasicSalary * 0.40) as TotalEarnings, -- Basic + Allowances
    e.BasicSalary * 0.33 as TotalDeductions,
    e.BasicSalary + (e.BasicSalary * 0.40) - (e.BasicSalary * 0.33) as NetSalary, -- Earnings - Deductions
    'Processed' as Status,
    'Bank Transfer' as PaymentMethod
FROM Employees e
WHERE e.IsActive = 1;

-- SECTION 17: INSERT PAYSLIPS
INSERT INTO Payslips (PayrollID, PayslipNumber, PayslipData, IsEmailSent)
SELECT 
    p.PayrollID,
    CONCAT('PS-', p.EmployeeID, '-', p.PayPeriodYear, FORMAT(p.PayPeriodMonth, '00')) as PayslipNumber,
    CONCAT('Payslip for Employee ID: ', p.EmployeeID, ' for ', p.PayPeriodYear, '-', FORMAT(p.PayPeriodMonth, '00')) as PayslipData,
    1 as IsEmailSent
FROM Payroll p;

-- SECTION 18: INSERT PERFORMANCE REVIEWS
INSERT INTO PerformanceReviews (EmployeeID, ReviewerID, ReviewPeriodStart, ReviewPeriodEnd, OverallRating, Goals, Achievements, AreasForImprovement, ManagerComments, Status)
SELECT 
    e.EmployeeID,
    e.ManagerID,
    DATEADD(YEAR, -1, GETDATE()) as ReviewPeriodStart,
    DATEADD(DAY, -1, GETDATE()) as ReviewPeriodEnd,
    CASE 
        WHEN ABS(CHECKSUM(NEWID())) % 5 = 0 THEN 5.0
        WHEN ABS(CHECKSUM(NEWID())) % 4 = 0 THEN 4.5
        WHEN ABS(CHECKSUM(NEWID())) % 3 = 0 THEN 4.0
        WHEN ABS(CHECKSUM(NEWID())) % 2 = 0 THEN 3.5
        ELSE 3.0
    END as OverallRating,
    CASE e.Position
        WHEN 'System Administrator' THEN 'Maintain 99.9% system uptime, implement security protocols'
        WHEN 'HR Manager' THEN 'Improve employee satisfaction by 15%, streamline recruitment process'
        WHEN 'IT Manager' THEN 'Lead digital transformation, improve team productivity'
        WHEN 'Senior Developer' THEN 'Mentor junior developers, deliver high-quality code'
        ELSE 'Meet department objectives, professional development'
    END as Goals,
    CASE e.Position
        WHEN 'System Administrator' THEN 'Achieved 99.8% uptime, implemented new backup system'
        WHEN 'HR Manager' THEN 'Increased satisfaction by 12%, reduced hiring time by 25%'
        WHEN 'IT Manager' THEN 'Successfully migrated to cloud infrastructure'
        WHEN 'Senior Developer' THEN 'Led 3 major projects, mentored 2 junior developers'
        ELSE 'Exceeded targets, completed training programs'
    END as Achievements,
    'Communication skills, time management' as AreasForImprovement,
    'Strong performer with consistent results' as ManagerComments,
    'Completed' as Status
FROM Employees e
WHERE e.IsActive = 1 AND e.ManagerID IS NOT NULL;

-- SECTION 19: INSERT KPI TRACKING
INSERT INTO KPITracking (EmployeeID, KPIName, Target, Actual, TrackingMonth, TrackingYear)
SELECT 
    e.EmployeeID,
    CASE e.Position
        WHEN 'Sales Manager' THEN 'Monthly Sales Target'
        WHEN 'Sales Representative' THEN 'Sales Quota'
        WHEN 'Developer' THEN 'Code Quality Score'
        WHEN 'Senior Developer' THEN 'Project Delivery Rate'
        WHEN 'HR Manager' THEN 'Employee Retention Rate'
        WHEN 'Finance Manager' THEN 'Budget Accuracy'
        ELSE 'Performance Rating'
    END as KPIName,
    CASE e.Position
        WHEN 'Sales Manager' THEN 100000.00
        WHEN 'Sales Representative' THEN 50000.00
        WHEN 'Developer' THEN 85.0
        WHEN 'Senior Developer' THEN 95.0
        WHEN 'HR Manager' THEN 90.0
        WHEN 'Finance Manager' THEN 98.0
        ELSE 80.0
    END as Target,
    CASE e.Position
        WHEN 'Sales Manager' THEN 95000.00 + (ABS(CHECKSUM(NEWID())) % 20000)
        WHEN 'Sales Representative' THEN 45000.00 + (ABS(CHECKSUM(NEWID())) % 15000)
        WHEN 'Developer' THEN 80.0 + (ABS(CHECKSUM(NEWID())) % 15)
        WHEN 'Senior Developer' THEN 90.0 + (ABS(CHECKSUM(NEWID())) % 10)
        WHEN 'HR Manager' THEN 85.0 + (ABS(CHECKSUM(NEWID())) % 10)
        WHEN 'Finance Manager' THEN 95.0 + (ABS(CHECKSUM(NEWID())) % 5)
        ELSE 75.0 + (ABS(CHECKSUM(NEWID())) % 15)
    END as Actual,
    MONTH(GETDATE()) as TrackingMonth,
    YEAR(GETDATE()) as TrackingYear
FROM Employees e
WHERE e.IsActive = 1;

-- SECTION 20: INSERT JOB POSTINGS
INSERT INTO JobPostings (JobTitle, DepartmentID, JobDescription, Requirements, SalaryRangeMin, SalaryRangeMax, ClosingDate, Status, PostedBy)
VALUES
('Senior Software Engineer', 2, 'Lead development of enterprise applications using modern technologies', 'Bachelor''s degree in Computer Science, 5+ years experience, expertise in Java/Spring Boot', 80000, 100000, DATEADD(DAY, 30, GETDATE()), 'Open', 'hr.manager'),
('Marketing Coordinator', 5, 'Coordinate marketing campaigns and brand initiatives', 'Bachelor''s degree in Marketing, 2+ years experience, strong communication skills', 45000, 55000, DATEADD(DAY, 25, GETDATE()), 'Open', 'hr.manager'),
('Financial Analyst', 3, 'Analyze financial data and prepare reports for management', 'Bachelor''s degree in Finance/Accounting, CPA preferred, 3+ years experience', 60000, 75000, DATEADD(DAY, 20, GETDATE()), 'Open', 'hr.manager'),
('Sales Executive', 4, 'Drive sales growth and manage client relationships', 'Bachelor''s degree, 2+ years sales experience, excellent interpersonal skills', 50000, 70000, DATEADD(DAY, 35, GETDATE()), 'Open', 'hr.manager'),
('DevOps Engineer', 2, 'Manage CI/CD pipelines and cloud infrastructure', 'Bachelor''s degree in IT, 4+ years experience, AWS/Azure certification preferred', 75000, 95000, DATEADD(DAY, 28, GETDATE()), 'Open', 'hr.manager');

-- SECTION 21: INSERT JOB APPLICATIONS
INSERT INTO JobApplications (JobID, ApplicantName, Email, Phone, ResumeFile, CoverLetter, Status, AssignedTo) VALUES
(1, 'Alex Johnson', 'alex.johnson@email.com', '+1-555-2001', 'alex_johnson_resume.pdf', 'I am excited to apply for the Senior Software Engineer position...', 'Applied', 3),
(1, 'Maria Rodriguez', 'maria.rodriguez@email.com', '+1-555-2002', 'maria_rodriguez_resume.pdf', 'With my 6 years of experience in software development...', 'Shortlisted', 3),
(2, 'Tom Wilson', 'tom.wilson@email.com', '+1-555-2003', 'tom_wilson_resume.pdf', 'I believe my marketing background makes me ideal for this role...', 'Applied', 3),
(3, 'Sarah Kim', 'sarah.kim@email.com', '+1-555-2004', 'sarah_kim_resume.pdf', 'My analytical skills and finance expertise align perfectly...', 'Shortlisted', 3),
(4, 'Mike Thompson', 'mike.thompson@email.com', '+1-555-2005', 'mike_thompson_resume.pdf', 'I have consistently exceeded sales targets in my previous roles...', 'Interview Scheduled', 3),
(5, 'Jennifer Lee', 'jennifer.lee@email.com', '+1-555-2006', 'jennifer_lee_resume.pdf', 'My DevOps experience includes managing large-scale deployments...', 'Applied', 3);

-- SECTION 22: INSERT INTERVIEW SCHEDULE
INSERT INTO InterviewSchedule (ApplicationID, InterviewDate, InterviewType, InterviewerID, Location, Status)
VALUES
(2, DATEADD(DAY, 2, GETDATE()), 'Technical', 4, 'Conference Room A', 'Scheduled'),
(4, DATEADD(DAY, 3, GETDATE()), 'HR', 2, 'HR Office', 'Scheduled'),
(5, DATEADD(DAY, 1, GETDATE()), 'Panel', 9, 'Conference Room B', 'Scheduled'),
(2, DATEADD(DAY, 5, GETDATE()), 'Final', 4, 'IT Manager Office', 'Scheduled');

-- SECTION 23: INSERT DOCUMENTS  
INSERT INTO Documents (EmployeeID, DocumentType, FileName, OriginalFileName, FilePath, Description, ExpiryDate, UploadedBy)
VALUES
(1, 'Personal', 'john_smith_id.pdf', 'ID_Copy.pdf', '/documents/personal/john_smith_id.pdf', 'Employee identification document', DATEADD(YEAR, 5, GETDATE()), 'hr.assistant'),
(2, 'Contract', 'sarah_johnson_contract.pdf', 'Employment_Contract.pdf', '/documents/contracts/sarah_johnson_contract.pdf', 'Employment contract', DATEADD(YEAR, 2, GETDATE()), 'hr.manager'),
(4, 'Training', 'michael_brown_cert.pdf', 'Training_Certificate.pdf', '/documents/training/michael_brown_cert.pdf', 'Project Management certification', DATEADD(YEAR, 3, GETDATE()), 'hr.assistant'),
(7, 'Personal', 'emily_davis_id.pdf', 'ID_Copy.pdf', '/documents/personal/emily_davis_id.pdf', 'Employee identification document', DATEADD(YEAR, 5, GETDATE()), 'hr.assistant'),
(9, 'Contract', 'david_wilson_contract.pdf', 'Employment_Contract.pdf', '/documents/contracts/david_wilson_contract.pdf', 'Employment contract', DATEADD(YEAR, 2, GETDATE()), 'hr.manager');

-- SECTION 24: INSERT SYSTEM LOGS
INSERT INTO SystemLogs (Username, Action, Module, Description, IPAddress, LogLevel, Status) VALUES
('admin', 'LOGIN', 'Authentication', 'System administrator logged in successfully', '192.168.1.100', 'INFO', 'SUCCESS'),
('hr.manager', 'LOGIN', 'Authentication', 'HR Manager logged in', '192.168.1.105', 'INFO', 'SUCCESS'),
('it.manager', 'LOGIN', 'Authentication', 'IT Manager logged in', '192.168.1.110', 'INFO', 'SUCCESS'),
('dev.senior', 'VIEW_PROFILE', 'Employee', 'Viewed own employee profile', '192.168.1.115', 'INFO', 'SUCCESS'),
('finance.manager', 'GENERATE_REPORT', 'Reports', 'Generated monthly payroll report', '192.168.1.120', 'INFO', 'SUCCESS'),
('sales.manager', 'UPDATE_KPI', 'Performance', 'Updated KPI targets for sales team', '192.168.1.125', 'INFO', 'SUCCESS'),
('hr.assistant', 'CREATE_EMPLOYEE', 'Employee', 'Added new employee record', '192.168.1.106', 'INFO', 'SUCCESS'),
('admin', 'BACKUP_DATABASE', 'System', 'Performed scheduled database backup', '192.168.1.100', 'INFO', 'SUCCESS'),
('dev.fullstack', 'LOGIN', 'Authentication', 'Developer logged in', '192.168.1.116', 'INFO', 'SUCCESS'),
('accountant', 'PROCESS_PAYROLL', 'Payroll', 'Processed monthly payroll', '192.168.1.121', 'INFO', 'SUCCESS'),
('sales.rep', 'UPDATE_PROFILE', 'Employee', 'Updated contact information', '192.168.1.126', 'INFO', 'SUCCESS'),
('hr.manager', 'APPROVE_LEAVE', 'Leave Management', 'Approved leave request', '192.168.1.105', 'INFO', 'SUCCESS'),
('it.manager', 'SYSTEM_MAINTENANCE', 'System', 'Performed system maintenance', '192.168.1.110', 'WARN', 'SUCCESS'),
('admin', 'USER_ACCESS_DENIED', 'Security', 'Unauthorized access attempt blocked', '192.168.1.200', 'ERROR', 'FAILED'),
('dev.junior', 'LOGIN', 'Authentication', 'Junior developer first login', '192.168.1.117', 'INFO', 'SUCCESS');

-- SECTION 25: INSERT DATA BACKUPS
INSERT INTO DataBackups (BackupName, BackupType, BackupPath, BackupSize, Duration, Status, CreatedBy) VALUES
('Daily_Backup_' + FORMAT(DATEADD(DAY, -1, GETDATE()), 'yyyyMMdd'), 'Full', '/backups/daily/backup_' + FORMAT(DATEADD(DAY, -1, GETDATE()), 'yyyyMMdd') + '.bak', 2048, 45, 'Completed', 'admin'),
('Weekly_Backup_' + FORMAT(DATEADD(DAY, -7, GETDATE()), 'yyyyMMdd'), 'Full', '/backups/weekly/backup_' + FORMAT(DATEADD(DAY, -7, GETDATE()), 'yyyyMMdd') + '.bak', 2156, 60, 'Completed', 'admin'),
('Incremental_Backup_' + FORMAT(GETDATE(), 'yyyyMMdd'), 'Incremental', '/backups/incremental/inc_' + FORMAT(GETDATE(), 'yyyyMMdd') + '.bak', 256, 15, 'Completed', 'admin'),
('Monthly_Archive_' + FORMAT(EOMONTH(GETDATE(), -1), 'yyyyMM'), 'Archive', '/backups/archive/archive_' + FORMAT(EOMONTH(GETDATE(), -1), 'yyyyMM') + '.bak', 1945, 180, 'Completed', 'admin');

-- SECTION 26: DISPLAY COMPREHENSIVE SUMMARY
SELECT 'COMPREHENSIVE SAMPLE DATA CREATED SUCCESSFULLY!' as Message;

PRINT '';
PRINT '=================================================';
PRINT 'COMPREHENSIVE DATA SUMMARY';
PRINT '=================================================';

SELECT 
    'Employee Details' as TableName, 
    COUNT(*) as RecordCount 
FROM EmployeeDetails
UNION ALL
SELECT 'Roles', COUNT(*) FROM Roles
UNION ALL
SELECT 'Departments', COUNT(*) FROM Departments
UNION ALL
SELECT 'Employees', COUNT(*) FROM Employees
UNION ALL
SELECT 'Users', COUNT(*) FROM Users
UNION ALL
SELECT 'Leave Types', COUNT(*) FROM LeaveTypes
UNION ALL
SELECT 'Leave Balance', COUNT(*) FROM LeaveBalance
UNION ALL
SELECT 'Leave Requests', COUNT(*) FROM LeaveRequests
UNION ALL
SELECT 'Salary Components', COUNT(*) FROM SalaryComponents
UNION ALL
SELECT 'Employee Salary Structure', COUNT(*) FROM EmployeeSalaryStructure
UNION ALL
SELECT 'Emergency Contacts', COUNT(*) FROM EmergencyContacts
UNION ALL
SELECT 'Attendance Records', COUNT(*) FROM Attendance
UNION ALL
SELECT 'Payroll Records', COUNT(*) FROM Payroll
UNION ALL
SELECT 'Payslips', COUNT(*) FROM Payslips
UNION ALL
SELECT 'Performance Reviews', COUNT(*) FROM PerformanceReviews
UNION ALL
SELECT 'KPI Tracking', COUNT(*) FROM KPITracking
UNION ALL
SELECT 'Job Postings', COUNT(*) FROM JobPostings
UNION ALL
SELECT 'Job Applications', COUNT(*) FROM JobApplications
UNION ALL
SELECT 'Interview Schedule', COUNT(*) FROM InterviewSchedule
UNION ALL
SELECT 'Documents', COUNT(*) FROM Documents
UNION ALL
SELECT 'System Logs', COUNT(*) FROM SystemLogs
UNION ALL
SELECT 'Data Backups', COUNT(*) FROM DataBackups
ORDER BY TableName;

PRINT '';
PRINT '=================================================';
PRINT 'USER LOGIN CREDENTIALS';
PRINT '=================================================';
PRINT 'admin / admin123 (Admin)';
PRINT 'hr.manager / hr2024! (HR)';
PRINT 'hr.assistant / assist123 (HR)';
PRINT 'it.manager / itboss123 (IT)';
PRINT 'dev.senior / developer1 (IT)';
PRINT 'dev.fullstack / fullstack99 (IT)';
PRINT 'dev.junior / junior123 (IT)';
PRINT 'devops / devops123 (IT)';
PRINT 'finance.manager / finance2024 (Finance)';
PRINT 'accountant / account123 (Finance)';
PRINT 'accountant.jr / junior456 (Finance)';
PRINT 'sales.manager / sales2024! (Management)';
PRINT 'sales.rep / salesrep1 (Employee)';
PRINT 'sales.rep2 / salesrep2 (Employee)';
PRINT 'marketing / marketing1 (Employee)';
PRINT '';
PRINT '=================================================';
PRINT 'SAMPLE DATA FEATURES';
PRINT '=================================================';
PRINT '• 15 Employees across 5 departments';
PRINT '• Complete salary structures with earnings and deductions';
PRINT '• Attendance records for the last 10 working days';
PRINT '• Leave management with balances and requests';
PRINT '• Performance reviews and KPI tracking';
PRINT '• Active recruitment with job postings and applications';
PRINT '• Interview scheduling system';
PRINT '• Document management with various document types';
PRINT '• Comprehensive system logging';
PRINT '• Automated backup records';
PRINT '• Complete payroll processing data';
PRINT '';
PRINT 'Database is ready for comprehensive testing!';
PRINT '=================================================';
GO
-- Drop tables in reverse dependency order (SQL Server syntax)
IF OBJECT_ID('dbo.system_logs','U') IS NOT NULL DROP TABLE dbo.system_logs;
IF OBJECT_ID('dbo.kpis','U') IS NOT NULL DROP TABLE dbo.kpis;
IF OBJECT_ID('dbo.onboarding_plans','U') IS NOT NULL DROP TABLE dbo.onboarding_plans;
IF OBJECT_ID('dbo.offers','U') IS NOT NULL DROP TABLE dbo.offers;
IF OBJECT_ID('dbo.interviews','U') IS NOT NULL DROP TABLE dbo.interviews;
IF OBJECT_ID('dbo.documents','U') IS NOT NULL DROP TABLE dbo.documents;
IF OBJECT_ID('dbo.attendance','U') IS NOT NULL DROP TABLE dbo.attendance;
IF OBJECT_ID('dbo.leave_balances','U') IS NOT NULL DROP TABLE dbo.leave_balances;
IF OBJECT_ID('dbo.leave_requests','U') IS NOT NULL DROP TABLE dbo.leave_requests;
IF OBJECT_ID('dbo.payrolls','U') IS NOT NULL DROP TABLE dbo.payrolls;
IF OBJECT_ID('dbo.performance_reviews','U') IS NOT NULL DROP TABLE dbo.performance_reviews;
IF OBJECT_ID('dbo.reminders','U') IS NOT NULL DROP TABLE dbo.reminders;
IF OBJECT_ID('dbo.applications','U') IS NOT NULL DROP TABLE dbo.applications;
IF OBJECT_ID('dbo.jobs','U') IS NOT NULL DROP TABLE dbo.jobs;
IF OBJECT_ID('dbo.users','U') IS NOT NULL DROP TABLE dbo.users;
IF OBJECT_ID('dbo.roles','U') IS NOT NULL DROP TABLE dbo.roles;
IF OBJECT_ID('dbo.employees','U') IS NOT NULL DROP TABLE dbo.employees;
IF OBJECT_ID('dbo.leave_types','U') IS NOT NULL DROP TABLE dbo.leave_types;
IF OBJECT_ID('dbo.departments','U') IS NOT NULL DROP TABLE dbo.departments;

-- Table for Departments
CREATE TABLE departments (
    department_id INT IDENTITY(1,1) PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE
);

-- Table for Roles
CREATE TABLE roles (
    role_id INT IDENTITY(1,1) PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE
);

-- Table for Employees
CREATE TABLE employees (
    employee_id VARCHAR(20) PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20),
    date_of_birth DATE,
    gender VARCHAR(10),
    address NVARCHAR(MAX),
    position VARCHAR(100),
    department_id INT,
    manager_id VARCHAR(20),
    start_date DATE NOT NULL,
    employment_type VARCHAR(20),
    basic_salary DECIMAL(10, 2),
    contract_end_date DATE,
    emergency_contact_name VARCHAR(100),
    emergency_contact_phone VARCHAR(20),
    emergency_contact_relationship VARCHAR(50),
    FOREIGN KEY (department_id) REFERENCES departments(department_id),
    FOREIGN KEY (manager_id) REFERENCES employees(employee_id)
);

-- Table for Users
CREATE TABLE users (
    username VARCHAR(50) PRIMARY KEY,
    password NVARCHAR(MAX) NOT NULL, -- Plain text (NOT for production)
    role_id INT,
    employee_id VARCHAR(20) UNIQUE,
    status VARCHAR(20) DEFAULT 'Active',
    last_login DATETIME2,
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    FOREIGN KEY (role_id) REFERENCES roles(role_id)
);

-- Table for Jobs
CREATE TABLE jobs (
    job_id VARCHAR(20) PRIMARY KEY,
    job_title VARCHAR(100) NOT NULL,
    department_id INT,
    job_description NVARCHAR(MAX),
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

-- Table for Applications
CREATE TABLE applications (
    application_id INT IDENTITY(1,1) PRIMARY KEY,
    job_id VARCHAR(20),
    candidate_name VARCHAR(100) NOT NULL,
    candidate_email VARCHAR(100) NOT NULL,
    application_date DATE,
    status VARCHAR(20),
    resume_path NVARCHAR(MAX),
    skills NVARCHAR(MAX),
    FOREIGN KEY (job_id) REFERENCES jobs(job_id)
);

-- Table for Leave Requests
CREATE TABLE leave_requests (
    leave_request_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    leave_type VARCHAR(50),
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    reason NVARCHAR(MAX),
    status VARCHAR(20) DEFAULT 'Pending',
    approved_by VARCHAR(50), -- username or employee_id
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);

-- Table for Performance Reviews
CREATE TABLE performance_reviews (
    review_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    review_date DATE,
    reviewer_id VARCHAR(20),
    rating DECIMAL(3, 2),
    comments NVARCHAR(MAX),
    goals NVARCHAR(MAX),
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    FOREIGN KEY (reviewer_id) REFERENCES employees(employee_id)
);

-- Table for Reminders (personal reminders per employee)
CREATE TABLE reminders (
    reminder_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    title NVARCHAR(200) NOT NULL,
    description NVARCHAR(MAX),
    due_date DATE,
    severity VARCHAR(20), -- urgent, warning, info
    status VARCHAR(20) DEFAULT 'Pending', -- Pending, Done, Snoozed
    created_at DATETIME2 DEFAULT SYSUTCDATETIME(),
    updated_at DATETIME2,
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);

-- Helpful indexes for reminder queries
CREATE INDEX IX_reminders_employee ON reminders(employee_id);
CREATE INDEX IX_reminders_due_date ON reminders(due_date);

-- Table for Payrolls
CREATE TABLE payrolls (
    payroll_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    pay_period_start DATE NOT NULL,
    pay_period_end DATE NOT NULL,
    basic_salary DECIMAL(10, 2),
    allowances NVARCHAR(MAX), -- store JSON text if needed
    deductions NVARCHAR(MAX), -- store JSON text if needed
    net_salary DECIMAL(10, 2),
    status VARCHAR(20) DEFAULT 'Pending',
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);

-- Table for Leave Types
CREATE TABLE leave_types (
    leave_type_id INT IDENTITY(1,1) PRIMARY KEY,
    leave_type_name VARCHAR(50) NOT NULL UNIQUE,
    default_days_allowed INT
);

-- Table for Leave Balances
CREATE TABLE leave_balances (
    leave_balance_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    leave_type_id INT NOT NULL,
    year INT NOT NULL,
    allocated_days INT,
    used_days INT DEFAULT 0,
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    FOREIGN KEY (leave_type_id) REFERENCES leave_types(leave_type_id),
    CONSTRAINT uq_leave_balance UNIQUE (employee_id, leave_type_id, year)
);

-- Table for Attendance
CREATE TABLE attendance (
    attendance_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    attendance_date DATE NOT NULL,
    check_in_time TIME,
    check_out_time TIME,
    status VARCHAR(20), -- Present, Absent, On Leave
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id),
    CONSTRAINT uq_attendance UNIQUE (employee_id, attendance_date)
);

-- Table for Documents
CREATE TABLE documents (
    document_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    document_type VARCHAR(50),
    file_path NVARCHAR(MAX) NOT NULL,
    upload_date DATETIME2 DEFAULT SYSUTCDATETIME(),
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);

-- Table for Interviews
CREATE TABLE interviews (
    interview_id INT IDENTITY(1,1) PRIMARY KEY,
    application_id INT NOT NULL,
    interviewer_id VARCHAR(20),
    interview_date DATETIME2,
    interview_type VARCHAR(50),
    feedback NVARCHAR(MAX),
    rating DECIMAL(3, 2),
    FOREIGN KEY (application_id) REFERENCES applications(application_id),
    FOREIGN KEY (interviewer_id) REFERENCES employees(employee_id)
);

-- Table for Offers
CREATE TABLE offers (
    offer_id INT IDENTITY(1,1) PRIMARY KEY,
    application_id INT NOT NULL,
    offer_date DATE,
    status VARCHAR(20),
    salary_offered DECIMAL(10, 2),
    start_date DATE,
    FOREIGN KEY (application_id) REFERENCES applications(application_id)
);

-- Table for Onboarding Plans
CREATE TABLE onboarding_plans (
    plan_id INT IDENTITY(1,1) PRIMARY KEY,
    plan_name VARCHAR(150) NOT NULL,
    application_id INT NULL,
    candidate_name VARCHAR(150) NOT NULL,
    position VARCHAR(150) NOT NULL,
    department VARCHAR(100) NULL,
    manager VARCHAR(150) NULL,
    start_date DATE NOT NULL,
    duration_days INT NOT NULL,
    location VARCHAR(120) NULL,
    email VARCHAR(150) NULL,
    phone VARCHAR(50) NULL,
    status VARCHAR(50) NOT NULL,
    notes NVARCHAR(MAX) NULL,
    created_at DATETIME2 DEFAULT SYSUTCDATETIME(),
    FOREIGN KEY (application_id) REFERENCES applications(application_id)
);

-- Table for KPIs (Key Performance Indicators)
CREATE TABLE kpis (
    kpi_id INT IDENTITY(1,1) PRIMARY KEY,
    employee_id VARCHAR(20) NOT NULL,
    kpi_name VARCHAR(100),
    target VARCHAR(255),
    actual VARCHAR(255),
    review_period VARCHAR(50),
    FOREIGN KEY (employee_id) REFERENCES employees(employee_id)
);

-- Table for System Logs
CREATE TABLE system_logs (
    log_id INT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50),
    action VARCHAR(100),
    log_timestamp DATETIME2 DEFAULT SYSUTCDATETIME(),
    details NVARCHAR(MAX),
    FOREIGN KEY (username) REFERENCES users(username)
);


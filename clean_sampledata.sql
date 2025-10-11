-- Clear existing data in reverse order of dependencies
-- Truncate order respecting FK constraints (disable then enable constraints if needed)

DELETE FROM kpis;
DELETE FROM onboarding_plans;
DELETE FROM offers;
DELETE FROM interviews;
DELETE FROM documents;
DELETE FROM attendance;
DELETE FROM leave_balances;
DELETE FROM leave_requests;
DELETE FROM payrolls;
DELETE FROM performance_reviews;
DELETE FROM reminders;
DELETE FROM applications;
DELETE FROM jobs;
DELETE FROM users;
DELETE FROM employees;
DELETE FROM roles;
DELETE FROM departments;
DELETE FROM leave_types;

-- Insert sample data into 'departments'
SET IDENTITY_INSERT departments ON;
INSERT INTO departments (department_id, department_name) VALUES
(1, 'IT'),
(2, 'Human Resources'),
(3, 'Finance'),
(4, 'Marketing'),
(5, 'Operations');
SET IDENTITY_INSERT departments OFF;

-- Insert sample data into 'roles'
SET IDENTITY_INSERT roles ON;
INSERT INTO roles (role_id, role_name) VALUES
(1, 'Admin'),
(2, 'HR'),
(3, 'IT'),
(4, 'Employee'),
(5, 'Finance'),
(6, 'Management');
SET IDENTITY_INSERT roles OFF;

-- Insert sample data into 'employees'
INSERT INTO employees (employee_id, first_name, last_name, email, phone, date_of_birth, gender, address, position, department_id, manager_id, start_date, employment_type, basic_salary) VALUES
('EMP001', 'Pulina', 'Admin', 'pulina@example.com', '111-222-3301', '1990-01-15', 'Male', '101 Admin Lane', 'System Administrator', 1, NULL, '2022-01-10', 'Full-time', 90000.00),
('EMP002', 'Minosh', 'HR', 'minosh@example.com', '111-222-3302', '1988-05-20', 'Male', '102 HR Drive', 'HR Manager', 2, NULL, '2021-11-05', 'Full-time', 85000.00),
('EMP003', 'Danush', 'Manager', 'danush@example.com', '111-222-3303', '1985-09-10', 'Male', '103 Management Ct', 'IT Manager', 1, 'EMP001', '2021-09-01', 'Full-time', 95000.00),
('EMP004', 'Dananjana', 'Dev', 'dananjana@example.com', '111-222-3304', '1992-07-22', 'Female', '201 Code Street', 'Software Engineer', 1, 'EMP003', '2023-02-15', 'Full-time', 75000.00),
('EMP005', 'Imasha', 'QA', 'imasha@example.com', '111-222-3305', '1994-03-30', 'Female', '202 Test Avenue', 'QA Engineer', 1, 'EMP003', '2023-03-20', 'Full-time', 72000.00),
('EMP006', 'Thirini', 'Finance', 'thirini@example.com', '111-222-3306', '1991-11-12', 'Female', '301 Money Road', 'Accountant', 3, NULL, '2022-08-18', 'Full-time', 68000.00),
('EMP007', 'Tharusha', 'Marketing', 'tharusha@example.com', '111-222-3307', '1995-06-05', 'Male', '401 Ad Boulevard', 'Marketing Specialist', 4, NULL, '2023-05-25', 'Full-time', 65000.00),
('EMP008', 'Chanduma', 'Recruiter', 'chanduma@example.com', '111-222-3308', '1993-08-19', 'Female', '104 HR Drive', 'Recruiter', 2, 'EMP002', '2022-10-01', 'Full-time', 63000.00),
('EMP009', 'Kawindu', 'Analyst', 'kawindu@example.com', '111-222-3309', '1996-12-25', 'Male', '302 Data Plaza', 'Financial Analyst', 3, 'EMP006', '2023-07-01', 'Full-time', 70000.00);

-- Insert user accounts for each employee
INSERT INTO users (username, password, role_id, employee_id, status) VALUES
('pulina', 'password', 1, 'EMP001', 'Active'),       -- Admin
('minosh', 'password', 2, 'EMP002', 'Active'),       -- HR
('danush', 'password', 3, 'EMP003', 'Active'),       -- IT
('dananjana', 'password', 4, 'EMP004', 'Active'),    -- Employee
('imasha', 'password', 4, 'EMP005', 'Active'),       -- Employee
('thirini', 'password', 5, 'EMP006', 'Active'),      -- Finance
('tharusha', 'password', 6, 'EMP007', 'Active'),     -- Management
('chanduma', 'password', 2, 'EMP008', 'Active'),     -- HR (Recruiter)
('kawindu', 'password', 5, 'EMP009', 'Active');      -- Finance

-- Insert sample data into 'jobs'
INSERT INTO jobs (job_id, job_title, department_id, job_description) VALUES
('JOB01', 'Senior Software Engineer', 1, 'Develop and maintain web applications.'),
('JOB02', 'HR Assistant', 2, 'Assist with daily HR tasks and recruitment.');

-- Insert sample data into 'applications'
-- Applications (use IDENTITY_INSERT because application_id is an IDENTITY in schema and we want deterministic IDs 1,2)
SET IDENTITY_INSERT applications ON;
INSERT INTO applications (application_id, job_id, candidate_name, candidate_email, application_date, status) VALUES
 (1, 'JOB01', 'John Doe', 'john.doe@email.com', '2024-05-10', 'Interviewing'),
 (2, 'JOB02', 'Jane Smith', 'jane.smith@email.com', '2024-05-12', 'Offer Extended');
SET IDENTITY_INSERT applications OFF;

-- Insert sample data into 'leave_types'
SET IDENTITY_INSERT leave_types ON;
INSERT INTO leave_types (leave_type_id, leave_type_name, default_days_allowed) VALUES
(1, 'Annual Leave', 20),
(2, 'Sick Leave', 10),
(3, 'Personal Leave', 5);
SET IDENTITY_INSERT leave_types OFF;

-- Insert sample data into 'leave_balances' for all employees
INSERT INTO leave_balances (employee_id, leave_type_id, year, allocated_days)
SELECT employee_id, 1, 2024, 20 FROM employees;
INSERT INTO leave_balances (employee_id, leave_type_id, year, allocated_days)
SELECT employee_id, 2, 2024, 10 FROM employees;
INSERT INTO leave_balances (employee_id, leave_type_id, year, allocated_days)
SELECT employee_id, 3, 2024, 5 FROM employees;

-- Insert sample data into 'leave_requests'
INSERT INTO leave_requests (employee_id, leave_type, start_date, end_date, reason, status, approved_by) VALUES
('EMP004', 'Annual Leave', '2024-07-20', '2024-07-25', 'Vacation', 'Approved', 'EMP003'),
('EMP005', 'Sick Leave', '2024-06-15', '2024-06-15', 'Flu', 'Approved', 'EMP003'),
('EMP007', 'Personal Leave', '2024-08-01', '2024-08-02', 'Family event', 'Pending', NULL);

-- Insert sample data into 'attendance'
INSERT INTO attendance (employee_id, attendance_date, check_in_time, check_out_time, status) VALUES
('EMP004', '2024-06-20', '09:05:00', '17:03:00', 'Present'),
('EMP005', '2024-06-20', '08:58:00', '17:00:00', 'Present'),
('EMP006', '2024-06-20', NULL, NULL, 'On Leave');

-- Insert sample data into 'performance_reviews'
INSERT INTO performance_reviews (employee_id, review_date, reviewer_id, rating, comments, goals) VALUES
('EMP004', '2024-06-01', 'EMP003', 4.5, 'Excellent performance, consistently meets targets.', 'Lead a small project in the next quarter.'),
('EMP005', '2024-06-01', 'EMP003', 4.0, 'Good work, attention to detail is improving.', 'Get certified in automated testing.');

-- Insert sample reminders
INSERT INTO reminders (employee_id, title, description, due_date, severity, status) VALUES
('EMP005', 'Team Townhall', 'Attend the monthly team townhall', DATEADD(DAY, 5, GETDATE()), 'info', 'Pending'),
('EMP005', 'Submit Timesheet', 'Submit timesheet for current month', DATEADD(DAY, 2, GETDATE()), 'urgent', 'Pending'),
('EMP004', 'Complete Training', 'Finish security awareness training', DATEADD(DAY, 9, GETDATE()), 'warning', 'Pending');

-- Insert sample data into 'payrolls'
INSERT INTO payrolls (employee_id, pay_period_start, pay_period_end, basic_salary, allowances, deductions, net_salary, status) VALUES
('EMP004', '2024-05-01', '2024-05-31', 75000.00, '{"bonus": 500}', '{"tax": 300}', 75200.00, 'Paid'),
('EMP005', '2024-05-01', '2024-05-31', 72000.00, '{"bonus": 400}', '{"tax": 280}', 72120.00, 'Paid'),
-- Current month payroll data
('EMP004', '2025-10-01', '2025-10-31', 76000.00, '{"bonus": 600}', '{"tax": 320}', 76280.00, 'Pending'),
('EMP005', '2025-10-01', '2025-10-31', 73000.00, '{"bonus": 450}', '{"tax": 290}', 73160.00, 'Paid'),
('EMP003', '2025-10-01', '2025-10-31', 85000.00, '{"bonus": 800}', '{"tax": 400}', 85400.00, 'Paid');

-- Insert sample data into 'documents'
INSERT INTO documents (employee_id, document_type, file_path) VALUES
('EMP004', 'Resume', '/documents/emp004_resume.pdf'),
('EMP005', 'ID Copy', '/documents/emp005_id.pdf');

-- Insert sample data into 'interviews' (depends on applications IDs 1,2)
INSERT INTO interviews (application_id, interviewer_id, interview_date, interview_type, feedback) VALUES
(1, 'EMP003', '2024-05-20 10:00:00', 'Technical', 'Strong technical skills, good fit for the team.');

-- Insert sample data into 'offers' (depends on application ID 2)
INSERT INTO offers (application_id, offer_date, status, salary_offered, start_date) VALUES
(2, '2024-05-18', 'Accepted', 60000.00, '2024-06-10');

-- Insert sample data into 'onboarding_plans' (optional; link to app 2)
INSERT INTO onboarding_plans (plan_name, application_id, candidate_name, position, department, manager, start_date, duration_days, location, email, phone, status, notes)
VALUES ('Standard 30-Day Onboarding', 2, 'Jane Smith', 'HR Assistant', 'Human Resources', 'Minosh HR', '2024-06-10', 30, 'Colombo HQ', 'jane.smith@email.com', '111-222-3302', 'Active', 'Standard 30-day plan.');

-- Insert sample data into 'kpis'
INSERT INTO kpis (employee_id, kpi_name, target, actual, review_period) VALUES
('EMP004', 'Bugs Fixed', '20 per month', '25', 'Q2 2024'),
('EMP005', 'Test Coverage', '85%', '88%', 'Q2 2024');


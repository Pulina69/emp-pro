package com.example.pg111.security;

import java.util.Arrays;
import java.util.List;

public class RolePermissions {
    
    // Employee Management Module Permissions
    public static final String EMPLOYEE_CREATE = "EMPLOYEE_CREATE";
    public static final String EMPLOYEE_READ = "EMPLOYEE_READ";
    public static final String EMPLOYEE_UPDATE = "EMPLOYEE_UPDATE";
    public static final String EMPLOYEE_DELETE = "EMPLOYEE_DELETE";
    public static final String EMPLOYEE_SEARCH = "EMPLOYEE_SEARCH";
    public static final String EMPLOYEE_DOCUMENTS = "EMPLOYEE_DOCUMENTS";
    public static final String EMPLOYEE_REMINDERS = "EMPLOYEE_REMINDERS";
    
    // Attendance & Leave Module Permissions
    public static final String ATTENDANCE_MARK = "ATTENDANCE_MARK";
    public static final String ATTENDANCE_VIEW_ALL = "ATTENDANCE_VIEW_ALL";
    public static final String ATTENDANCE_VIEW_OWN = "ATTENDANCE_VIEW_OWN";
    public static final String LEAVE_REQUEST = "LEAVE_REQUEST";
    public static final String LEAVE_APPROVE = "LEAVE_APPROVE";
    public static final String LEAVE_VIEW_ALL = "LEAVE_VIEW_ALL";
    public static final String LEAVE_VIEW_OWN = "LEAVE_VIEW_OWN";
    public static final String LEAVE_MANAGE = "LEAVE_MANAGE";
    
    // Payroll & Finance Module Permissions
    public static final String PAYROLL_PROCESS = "PAYROLL_PROCESS";
    public static final String PAYROLL_VIEW_ALL = "PAYROLL_VIEW_ALL";
    public static final String PAYROLL_VIEW_OWN = "PAYROLL_VIEW_OWN";
    public static final String PAYROLL_CALCULATE = "PAYROLL_CALCULATE";
    public static final String PAYROLL_REPORTS = "PAYROLL_REPORTS";
    public static final String PAYROLL_GENERATE_PAYSLIPS = "PAYROLL_GENERATE_PAYSLIPS";
    public static final String PAYSLIP_GENERATE = "PAYSLIP_GENERATE";
    public static final String FINANCE_MANAGE = "FINANCE_MANAGE";
    
    // Performance Management Module Permissions
    public static final String PERFORMANCE_CREATE = "PERFORMANCE_CREATE";
    public static final String PERFORMANCE_VIEW_ALL = "PERFORMANCE_VIEW_ALL";
    public static final String PERFORMANCE_VIEW_OWN = "PERFORMANCE_VIEW_OWN";
    public static final String PERFORMANCE_VIEW = "PERFORMANCE_VIEW";
    public static final String PERFORMANCE_UPDATE = "PERFORMANCE_UPDATE";
    public static final String PERFORMANCE_REVIEW = "PERFORMANCE_REVIEW";
    public static final String KPI_MANAGE = "KPI_MANAGE";
    public static final String FEEDBACK_GIVE = "FEEDBACK_GIVE";
    public static final String FEEDBACK_VIEW = "FEEDBACK_VIEW";
    
    // Recruitment & Onboarding Module Permissions
    public static final String JOB_POST = "JOB_POST";
    public static final String JOB_MANAGE = "JOB_MANAGE";
    public static final String APPLICATION_TRACK = "APPLICATION_TRACK";
    public static final String INTERVIEW_SCHEDULE = "INTERVIEW_SCHEDULE";
    public static final String ONBOARDING_MANAGE = "ONBOARDING_MANAGE";
    public static final String RECRUITMENT_REPORTS = "RECRUITMENT_REPORTS";
    public static final String RECRUITMENT_POST_JOBS = "RECRUITMENT_POST_JOBS";
    public static final String RECRUITMENT_MANAGE_APPLICATIONS = "RECRUITMENT_MANAGE_APPLICATIONS";
    public static final String RECRUITMENT_SCHEDULE_INTERVIEWS = "RECRUITMENT_SCHEDULE_INTERVIEWS";
    public static final String RECRUITMENT_ONBOARD = "RECRUITMENT_ONBOARD";
    
    // System & User Management Module Permissions
    public static final String USER_CREATE = "USER_CREATE";
    public static final String USER_UPDATE = "USER_UPDATE";
    public static final String USER_DELETE = "USER_DELETE";
    public static final String USER_VIEW_ALL = "USER_VIEW_ALL";
    public static final String USER_MANAGEMENT = "USER_MANAGEMENT";
    public static final String ROLE_MANAGE = "ROLE_MANAGE";
    public static final String SYSTEM_BACKUP = "SYSTEM_BACKUP";
    public static final String SYSTEM_ANALYTICS = "SYSTEM_ANALYTICS";
    public static final String SYSTEM_SETTINGS = "SYSTEM_SETTINGS";
    
    // General Permissions
    public static final String DASHBOARD_VIEW = "DASHBOARD_VIEW";
    public static final String PROFILE_VIEW = "PROFILE_VIEW";
    public static final String PROFILE_UPDATE = "PROFILE_UPDATE";
    public static final String NOTIFICATION_VIEW = "NOTIFICATION_VIEW";
    
    // Role-based permission mappings
    public static List<String> getAdminPermissions() {
        return Arrays.asList(
            // All employee management permissions
            EMPLOYEE_CREATE, EMPLOYEE_READ, EMPLOYEE_UPDATE, EMPLOYEE_DELETE, 
            EMPLOYEE_SEARCH, EMPLOYEE_DOCUMENTS, EMPLOYEE_REMINDERS,
            
            // All attendance and leave permissions
            ATTENDANCE_MARK, ATTENDANCE_VIEW_ALL, LEAVE_REQUEST, LEAVE_APPROVE, 
            LEAVE_VIEW_ALL, LEAVE_MANAGE,
            
            // All payroll permissions
            PAYROLL_PROCESS, PAYROLL_VIEW_ALL, PAYROLL_CALCULATE, PAYROLL_REPORTS, 
            PAYSLIP_GENERATE, PAYROLL_GENERATE_PAYSLIPS, FINANCE_MANAGE,
            
            // All performance permissions
            PERFORMANCE_CREATE, PERFORMANCE_VIEW_ALL, PERFORMANCE_VIEW, PERFORMANCE_UPDATE, 
            PERFORMANCE_REVIEW, KPI_MANAGE, FEEDBACK_GIVE, FEEDBACK_VIEW,
            
            // All recruitment permissions
            JOB_POST, JOB_MANAGE, APPLICATION_TRACK, INTERVIEW_SCHEDULE, 
            ONBOARDING_MANAGE, RECRUITMENT_REPORTS, RECRUITMENT_POST_JOBS,
            RECRUITMENT_MANAGE_APPLICATIONS, RECRUITMENT_SCHEDULE_INTERVIEWS, RECRUITMENT_ONBOARD,
            
            // All system permissions
            USER_CREATE, USER_UPDATE, USER_DELETE, USER_VIEW_ALL, USER_MANAGEMENT, ROLE_MANAGE, 
            SYSTEM_BACKUP, SYSTEM_ANALYTICS, SYSTEM_SETTINGS,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
    
    public static List<String> getHRPermissions() {
        return Arrays.asList(
            // Employee management (full access)
            EMPLOYEE_CREATE, EMPLOYEE_READ, EMPLOYEE_UPDATE, EMPLOYEE_DELETE, 
            EMPLOYEE_SEARCH, EMPLOYEE_DOCUMENTS, EMPLOYEE_REMINDERS,
            
            // Attendance and leave (full access)
            ATTENDANCE_VIEW_ALL, LEAVE_APPROVE, LEAVE_VIEW_ALL, LEAVE_MANAGE,
            
            // Payroll (view and process)
            PAYROLL_PROCESS, PAYROLL_VIEW_ALL, PAYSLIP_GENERATE, PAYROLL_GENERATE_PAYSLIPS, PAYROLL_REPORTS,
            
            // Performance (full access)
            PERFORMANCE_CREATE, PERFORMANCE_VIEW_ALL, PERFORMANCE_VIEW, PERFORMANCE_UPDATE, 
            PERFORMANCE_REVIEW, KPI_MANAGE, FEEDBACK_GIVE, FEEDBACK_VIEW,
            
            // Recruitment (full access)
            JOB_POST, JOB_MANAGE, APPLICATION_TRACK, INTERVIEW_SCHEDULE, 
            ONBOARDING_MANAGE, RECRUITMENT_REPORTS, RECRUITMENT_POST_JOBS,
            RECRUITMENT_MANAGE_APPLICATIONS, RECRUITMENT_SCHEDULE_INTERVIEWS, RECRUITMENT_ONBOARD,
            
            // Limited system access
            USER_CREATE, USER_UPDATE, USER_VIEW_ALL, USER_MANAGEMENT,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
    
    public static List<String> getEmployeePermissions() {
        return Arrays.asList(
            // Own employee data only
            EMPLOYEE_READ,
            
            // Own attendance and leave
            ATTENDANCE_MARK, ATTENDANCE_VIEW_OWN, LEAVE_REQUEST, LEAVE_VIEW_OWN,
            
            // Own payroll data
            PAYROLL_VIEW_OWN,
            
            // Own performance data
            PERFORMANCE_VIEW_OWN, PERFORMANCE_VIEW, FEEDBACK_GIVE,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
    
    public static List<String> getFinancePermissions() {
        return Arrays.asList(
            // Employee read access for payroll
            EMPLOYEE_READ, EMPLOYEE_SEARCH,
            
            // Attendance for payroll calculation
            ATTENDANCE_VIEW_ALL,
            
            // Full payroll access
            PAYROLL_PROCESS, PAYROLL_VIEW_ALL, PAYROLL_CALCULATE, PAYROLL_REPORTS, 
            PAYSLIP_GENERATE, PAYROLL_GENERATE_PAYSLIPS, FINANCE_MANAGE,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
    
    public static List<String> getManagerPermissions() {
        return Arrays.asList(
            // Team employee management
            EMPLOYEE_READ, EMPLOYEE_UPDATE, EMPLOYEE_SEARCH,
            
            // Team attendance and leave approval
            ATTENDANCE_VIEW_ALL, LEAVE_APPROVE, LEAVE_VIEW_ALL,
            
            // Team performance management
            PERFORMANCE_CREATE, PERFORMANCE_VIEW_ALL, PERFORMANCE_VIEW, PERFORMANCE_UPDATE, 
            PERFORMANCE_REVIEW, KPI_MANAGE, FEEDBACK_GIVE, FEEDBACK_VIEW,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
    
    public static List<String> getRecruitmentPermissions() {
        return Arrays.asList(
            // Employee management for recruitment
            EMPLOYEE_CREATE, EMPLOYEE_READ, EMPLOYEE_SEARCH,
            
            // Full recruitment access
            JOB_POST, JOB_MANAGE, APPLICATION_TRACK, INTERVIEW_SCHEDULE, 
            ONBOARDING_MANAGE, RECRUITMENT_REPORTS, RECRUITMENT_POST_JOBS,
            RECRUITMENT_MANAGE_APPLICATIONS, RECRUITMENT_SCHEDULE_INTERVIEWS, RECRUITMENT_ONBOARD,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
    
    public static List<String> getITAdminPermissions() {
        return Arrays.asList(
            // System management (full access)
            USER_CREATE, USER_UPDATE, USER_DELETE, USER_VIEW_ALL, USER_MANAGEMENT, ROLE_MANAGE, 
            SYSTEM_BACKUP, SYSTEM_ANALYTICS, SYSTEM_SETTINGS,
            
            // Read access to all modules for maintenance
            EMPLOYEE_READ, ATTENDANCE_VIEW_ALL, PAYROLL_VIEW_ALL, 
            PERFORMANCE_VIEW_ALL, PERFORMANCE_VIEW,
            
            // General permissions
            DASHBOARD_VIEW, PROFILE_VIEW, PROFILE_UPDATE, NOTIFICATION_VIEW
        );
    }
}

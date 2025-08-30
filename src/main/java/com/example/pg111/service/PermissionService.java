package com.example.pg111.service;

import com.example.pg111.entity.Role;
import com.example.pg111.entity.User;
import com.example.pg111.security.RolePermissions;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PermissionService {
    
    /**
     * Check if user has specific permission
     */
    public boolean hasPermission(User user, String permission) {
        if (user == null || permission == null) {
            return false;
        }
        
        Set<String> userPermissions = getUserPermissions(user);
        return userPermissions.contains(permission);
    }
    
    /**
     * Check if user has any of the specified permissions
     */
    public boolean hasAnyPermission(User user, String... permissions) {
        if (user == null || permissions == null || permissions.length == 0) {
            return false;
        }
        
        Set<String> userPermissions = getUserPermissions(user);
        for (String permission : permissions) {
            if (userPermissions.contains(permission)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Check if user has all specified permissions
     */
    public boolean hasAllPermissions(User user, String... permissions) {
        if (user == null || permissions == null || permissions.length == 0) {
            return false;
        }
        
        Set<String> userPermissions = getUserPermissions(user);
        for (String permission : permissions) {
            if (!userPermissions.contains(permission)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Get all permissions for a user based on their role
     */
    public Set<String> getUserPermissions(User user) {
        if (user == null || user.getRole() == null) {
            return new HashSet<>();
        }
        
        List<String> rolePermissions = getRolePermissions(user.getRole().getRoleName());
        return new HashSet<>(rolePermissions);
    }
    
    /**
     * Get permissions for a specific role
     */
    public List<String> getRolePermissions(String roleName) {
        if (roleName == null) {
            return new ArrayList<>();
        }
        
        switch (roleName.toUpperCase()) {
            case Role.ADMIN:
                return RolePermissions.getAdminPermissions();
            case Role.HR:
                return RolePermissions.getHRPermissions();
            case Role.EMPLOYEE:
                return RolePermissions.getEmployeePermissions();
            case Role.FINANCE:
                return RolePermissions.getFinancePermissions();
            case Role.MANAGER:
                return RolePermissions.getManagerPermissions();
            case Role.RECRUITMENT:
                return RolePermissions.getRecruitmentPermissions();
            case Role.IT_ADMIN:
                return RolePermissions.getITAdminPermissions();
            default:
                return new ArrayList<>();
        }
    }
    
    /**
     * Check if user can access employee module
     */
    public boolean canAccessEmployeeModule(User user) {
        return hasAnyPermission(user, 
            RolePermissions.EMPLOYEE_CREATE,
            RolePermissions.EMPLOYEE_READ,
            RolePermissions.EMPLOYEE_UPDATE,
            RolePermissions.EMPLOYEE_DELETE
        );
    }
    
    /**
     * Check if user can access attendance module
     */
    public boolean canAccessAttendanceModule(User user) {
        return hasAnyPermission(user,
            RolePermissions.ATTENDANCE_MARK,
            RolePermissions.ATTENDANCE_VIEW_ALL,
            RolePermissions.ATTENDANCE_VIEW_OWN
        );
    }
    
    /**
     * Check if user can access payroll module
     */
    public boolean canAccessPayrollModule(User user) {
        return hasAnyPermission(user,
            RolePermissions.PAYROLL_PROCESS,
            RolePermissions.PAYROLL_VIEW_ALL,
            RolePermissions.PAYROLL_VIEW_OWN
        );
    }
    
    /**
     * Check if user can access performance module
     */
    public boolean canAccessPerformanceModule(User user) {
        return hasAnyPermission(user,
            RolePermissions.PERFORMANCE_CREATE,
            RolePermissions.PERFORMANCE_VIEW_ALL,
            RolePermissions.PERFORMANCE_VIEW_OWN
        );
    }
    
    /**
     * Check if user can access recruitment module
     */
    public boolean canAccessRecruitmentModule(User user) {
        return hasAnyPermission(user,
            RolePermissions.JOB_POST,
            RolePermissions.JOB_MANAGE,
            RolePermissions.APPLICATION_TRACK
        );
    }
    
    /**
     * Check if user can access system module
     */
    public boolean canAccessSystemModule(User user) {
        return hasAnyPermission(user,
            RolePermissions.USER_CREATE,
            RolePermissions.USER_UPDATE,
            RolePermissions.SYSTEM_BACKUP,
            RolePermissions.SYSTEM_ANALYTICS
        );
    }
    
    /**
     * Check if user can view own data only or all data
     */
    public boolean canViewAllEmployeeData(User user) {
        return hasPermission(user, RolePermissions.EMPLOYEE_READ) && 
               !hasPermission(user, RolePermissions.EMPLOYEE_CREATE);
    }
    
    /**
     * Check if user can approve leave requests
     */
    public boolean canApproveLeave(User user) {
        return hasPermission(user, RolePermissions.LEAVE_APPROVE);
    }
    
    /**
     * Check if user can process payroll
     */
    public boolean canProcessPayroll(User user) {
        return hasPermission(user, RolePermissions.PAYROLL_PROCESS);
    }
    
    /**
     * Check if user can manage system settings
     */
    public boolean canManageSystem(User user) {
        return hasAnyPermission(user,
            RolePermissions.SYSTEM_SETTINGS,
            RolePermissions.USER_CREATE,
            RolePermissions.ROLE_MANAGE
        );
    }
}

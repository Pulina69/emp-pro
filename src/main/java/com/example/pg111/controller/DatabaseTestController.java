package com.example.pg111.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class DatabaseTestController {

    @Autowired
    private DataSource dataSource;

    @GetMapping("/connection")
    public Map<String, Object> testConnection() {
        Map<String, Object> result = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            result.put("status", "SUCCESS");
            result.put("message", "Database connection successful!");
            result.put("database", connection.getCatalog());
            result.put("url", connection.getMetaData().getURL());
            result.put("driver", connection.getMetaData().getDriverName());
            result.put("driverVersion", connection.getMetaData().getDriverVersion());
            result.put("timestamp", LocalDateTime.now().toString());
        } catch (SQLException e) {
            result.put("status", "ERROR");
            StringBuilder message = new StringBuilder("Database connection failed: ");
            message.append(e.getMessage());
            result.put("message", message.toString());
            result.put("error", e.getClass().getSimpleName());
            result.put("sqlState", e.getSQLState());
            result.put("errorCode", e.getErrorCode());
            result.put("timestamp", LocalDateTime.now().toString());
        }
        
        return result;
    }

    @GetMapping("/tables")
    public Map<String, Object> listTables() {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> tables = new ArrayList<>();
        
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            
            String query = "SELECT TABLE_NAME, TABLE_TYPE FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_TYPE = 'BASE TABLE' ORDER BY TABLE_NAME";
            ResultSet resultSet = statement.executeQuery(query);
            
            while (resultSet.next()) {
                Map<String, Object> table = new HashMap<>();
                table.put("tableName", resultSet.getString("TABLE_NAME"));
                table.put("tableType", resultSet.getString("TABLE_TYPE"));
                tables.add(table);
            }
            
            result.put("status", "SUCCESS");
            result.put("message", "Tables retrieved successfully!");
            result.put("totalTables", tables.size());
            result.put("tables", tables);
            result.put("timestamp", LocalDateTime.now().toString());
            
        } catch (SQLException e) {
            result.put("status", "ERROR");
            StringBuilder message = new StringBuilder("Failed to retrieve tables: ");
            message.append(e.getMessage());
            result.put("message", message.toString());
            result.put("error", e.getClass().getSimpleName());
            result.put("timestamp", LocalDateTime.now().toString());
        }
        
        return result;
    }

    @GetMapping("/roles")
    public Map<String, Object> testRolesTable() {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> roles = new ArrayList<>();
        
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            
            String query = "SELECT RoleID, RoleName, Description FROM Roles";
            ResultSet resultSet = statement.executeQuery(query);
            
            while (resultSet.next()) {
                Map<String, Object> role = new HashMap<>();
                role.put("roleId", resultSet.getInt("RoleID"));
                role.put("roleName", resultSet.getString("RoleName"));
                role.put("description", resultSet.getString("Description"));
                roles.add(role);
            }
            
            result.put("status", "SUCCESS");
            result.put("message", "Roles data retrieved successfully!");
            result.put("totalRoles", roles.size());
            result.put("roles", roles);
            result.put("timestamp", LocalDateTime.now().toString());
            
        } catch (SQLException e) {
            result.put("status", "ERROR");
            StringBuilder message = new StringBuilder("Failed to retrieve roles: ");
            message.append(e.getMessage());
            result.put("message", message.toString());
            result.put("error", e.getClass().getSimpleName());
            result.put("timestamp", LocalDateTime.now().toString());
        }
        
        return result;
    }

    @GetMapping("/departments")
    public Map<String, Object> testDepartmentsTable() {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> departments = new ArrayList<>();
        
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            
            String query = "SELECT DepartmentID, DepartmentName, Description, Location FROM Departments";
            ResultSet resultSet = statement.executeQuery(query);
            
            while (resultSet.next()) {
                Map<String, Object> dept = new HashMap<>();
                dept.put("departmentId", resultSet.getInt("DepartmentID"));
                dept.put("departmentName", resultSet.getString("DepartmentName"));
                dept.put("description", resultSet.getString("Description"));
                dept.put("location", resultSet.getString("Location"));
                departments.add(dept);
            }
            
            result.put("status", "SUCCESS");
            result.put("message", "Departments data retrieved successfully!");
            result.put("totalDepartments", departments.size());
            result.put("departments", departments);
            result.put("timestamp", LocalDateTime.now().toString());
            
        } catch (SQLException e) {
            result.put("status", "ERROR");
            StringBuilder message = new StringBuilder("Failed to retrieve departments: ");
            message.append(e.getMessage());
            result.put("message", message.toString());
            result.put("error", e.getClass().getSimpleName());
            result.put("timestamp", LocalDateTime.now().toString());
        }
        
        return result;
    }
}

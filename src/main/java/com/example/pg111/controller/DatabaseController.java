package com.example.pg111.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/database/raw")
public class DatabaseController {

    private static final String JDBC_URL = "jdbc:sqlserver://localhost\\MSSQLLocalDB;databaseName=master;encrypt=true;trustServerCertificate=true";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "1878983";

    @GetMapping("/connection")
    public Map<String, Object> testConnection() {
        Map<String, Object> result = new HashMap<>();
        try (Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD)) {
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
        try (Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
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
}
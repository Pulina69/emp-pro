package com.example.pg111.service;

import com.example.pg111.model.SystemLog;
import com.example.pg111.repository.SystemLogRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SystemLogService {
    private final SystemLogRepository systemLogRepository;

    public SystemLogService(SystemLogRepository systemLogRepository) {
        this.systemLogRepository = systemLogRepository;
    }

    public List<SystemLog> getAllLogs() {
        return systemLogRepository.findAll();
    }

    public List<SystemLog> getRecentLogs() {
        return systemLogRepository.findTop10ByOrderByTimestampDesc();
    }

    public SystemLog addLog(SystemLog log) {
        return systemLogRepository.save(log);
    }

    public void logLogin(String username) {
        SystemLog log = new SystemLog();
        log.setUsername(username);
        log.setAction("User Login");
        log.setTimestamp(java.time.LocalDateTime.now());
        log.setDetails("User " + username + " logged in successfully.");
        systemLogRepository.save(log);
    }

    public void logLeaveApproval(String approver, Integer leaveId) {
        SystemLog log = new SystemLog();
        log.setUsername(approver);
        log.setAction("Approve Leave");
        log.setTimestamp(java.time.LocalDateTime.now());
        log.setDetails("Approved leave request id " + leaveId);
        systemLogRepository.save(log);
    }
}

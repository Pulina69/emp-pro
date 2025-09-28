package com.example.pg111.controller;

import com.example.pg111.model.SystemLog;
import com.example.pg111.service.SystemLogService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/system-logs")
public class SystemLogController {
    private final SystemLogService systemLogService;

    public SystemLogController(SystemLogService systemLogService) {
        this.systemLogService = systemLogService;
    }

    @GetMapping
    public List<SystemLog> getAllLogs() {
        return systemLogService.getAllLogs();
    }

    @GetMapping("/recent")
    public List<SystemLog> getRecentLogs() {
        return systemLogService.getRecentLogs();
    }

    @PostMapping
    public SystemLog addLog(@RequestBody SystemLog log) {
        return systemLogService.addLog(log);
    }
}

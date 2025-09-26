package com.example.pg111.controller;

import com.example.pg111.service.BackupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpStatus;
import org.springframework.core.io.FileSystemResource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.file.Path;

@RestController
@RequestMapping("/api/backup")
public class BackupController {

    private final BackupService backupService;

    public BackupController(BackupService backupService) {
        this.backupService = backupService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> create() {
        try {
            // Use CSV backup by default
            return ResponseEntity.ok(backupService.createCsvBackup());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Backup failed: " + e.getMessage()));
        }
    }

    @GetMapping("/list")
    public ResponseEntity<?> list() {
        Logger log = LoggerFactory.getLogger(BackupController.class);
        try {
            List<BackupService.BackupFile> files = backupService.listBackups();
            log.info("BackupController: Found {} backup files.", files.size());
            for (BackupService.BackupFile f : files) {
                log.info("BackupController: file {} date {} size {}", f.name(), f.createdAt(), f.sizeBytes());
            }
            // Map to the shape expected by the existing frontend: filename/date
            List<Map<String, Object>> dto = files.stream()
                    .map(f -> {
                        Map<String, Object> m = new HashMap<>();
                        m.put("filename", f.name());
                        m.put("date", f.createdAt());
                        m.put("sizeBytes", f.sizeBytes());
                        return m;
                    })
                    .collect(Collectors.toList());
            log.info("BackupController: Returning {} backups to UI.", dto.size());
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            log.error("BackupController: Error listing backups: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/import")
    public ResponseEntity<?> restore(@RequestParam("file") String file) {
        try {
            return ResponseEntity.ok(backupService.restoreBackup(file));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Restore failed: " + e.getMessage()));
        }
    }

    @GetMapping("/download")
    public ResponseEntity<?> download(@RequestParam("file") String file) {
        Logger log = LoggerFactory.getLogger(BackupController.class);
        try {
            Path p = backupService.resolveBackupPath(file);
            FileSystemResource resource = new FileSystemResource(p.toFile());
            if (!resource.exists()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "File not found"));
            }
            String filename = p.getFileName().toString();
            ContentDisposition cd = ContentDisposition.attachment().filename(filename).build();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentDisposition(cd);
            String contentType = filename.endsWith(".zip") ? "application/zip" : "application/octet-stream";
            headers.add(HttpHeaders.CONTENT_TYPE, contentType);
            return new ResponseEntity<>(resource, headers, HttpStatus.OK);
        } catch (Exception e) {
            log.error("BackupController: Error downloading backup {}: {}", file, e.getMessage(), e);
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}

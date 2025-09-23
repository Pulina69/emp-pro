package com.example.pg111.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.nio.file.Files;

@Controller
public class StaticResourceController {
    
    @GetMapping("/styles.css")
    public ResponseEntity<byte[]> getStyles() {
        try {
            Resource resource = new ClassPathResource("static/styles.css");
            if (resource.exists()) {
                byte[] content = Files.readAllBytes(resource.getFile().toPath());
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.valueOf("text/css"));
                headers.setCacheControl("no-cache");
                return ResponseEntity.ok().headers(headers).body(content);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IOException e) {
            try {
                // Fallback: try reading as stream
                Resource resource = new ClassPathResource("static/styles.css");
                byte[] content = resource.getInputStream().readAllBytes();
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.valueOf("text/css"));
                headers.setCacheControl("no-cache");
                return ResponseEntity.ok().headers(headers).body(content);
            } catch (IOException fallbackException) {
                return ResponseEntity.notFound().build();
            }
        }
    }
}
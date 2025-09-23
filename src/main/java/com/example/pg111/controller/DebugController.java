package com.example.pg111.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DebugController {
    
    private static final Logger logger = LoggerFactory.getLogger(DebugController.class);
    
    @GetMapping("/css-test")
    public String cssTestPage() {
        return "css-test";
    }
    
    @GetMapping("/debug/css")
    @ResponseBody
    public String debugCSS() {
        try {
            // Check if CSS file exists in classpath
            ClassLoader classLoader = getClass().getClassLoader();
            
            // Try different paths
            String[] paths = {
                "static/styles.css",
                "styles.css",
                "/static/styles.css",
                "/styles.css"
            };
            
            StringBuilder result = new StringBuilder("CSS Debug Info:\n");
            
            for (String path : paths) {
                java.net.URL resource = classLoader.getResource(path);
                result.append("Path: ").append(path)
                      .append(" - Exists: ").append(resource != null);
                if (resource != null) {
                    result.append(" - URL: ").append(resource.toString());
                }
                result.append("\n");
            }
            
            // Check working directory
            result.append("Working Directory: ").append(System.getProperty("user.dir")).append("\n");
            
            // Check if file exists in target
            java.io.File targetCss = new java.io.File("target/classes/static/styles.css");
            result.append("Target CSS exists: ").append(targetCss.exists()).append("\n");
            
            if (targetCss.exists()) {
                result.append("Target CSS size: ").append(targetCss.length()).append(" bytes\n");
            }
            
            logger.info("CSS Debug: {}", result.toString());
            return result.toString();
            
        } catch (Exception e) {
            String error = "Error checking CSS: " + e.getMessage();
            logger.error(error, e);
            return error;
        }
    }
}
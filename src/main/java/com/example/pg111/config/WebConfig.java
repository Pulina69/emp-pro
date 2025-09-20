package com.example.pg111.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Specific handler for styles.css
        registry.addResourceHandler("/styles.css")
                .addResourceLocations("classpath:/static/", "classpath:/");
        
        registry.addResourceHandler("/css/**")
                .addResourceLocations("classpath:/static/css/");
        
        registry.addResourceHandler("/js/**")
                .addResourceLocations("classpath:/static/js/");
        
        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/");
        
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/", "classpath:/");
    }
    
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Remove conflicting view controller - let LoginController handle routing
    }
}

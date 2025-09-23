package com.example.pg111.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for API endpoints and testing
            .authorizeHttpRequests(authz -> authz
                // Public access for static resources - very permissive to ensure CSS loads
                .requestMatchers("/", "/index.html", "/login", "/autofill", "/register").permitAll()
                .requestMatchers("/styles.css", "/css/**", "/js/**", "/images/**", "/static/**").permitAll()
                .requestMatchers("/webjars/**", "/favicon.ico").permitAll()
                .requestMatchers("/debug/**", "/css-test").permitAll() // Allow debug endpoints and CSS test page
                .requestMatchers("/api/test/**").permitAll() // Allow database testing without authentication
                
                // Dashboard access - allow all since we handle authentication in controllers
                .requestMatchers("/admin-dashboard", "/hr-dashboard", "/it-dashboard", "/finance-dashboard", 
                               "/management-dashboard", "/recruitment-dashboard", "/employee-dashboard", "/dashboard").permitAll()
                
                // HTML resource pages - allow access
                .requestMatchers("/attendance/**", "/employee/**", "/payroll/**", "/performance/**", 
                               "/recruitment/**", "/system/**").permitAll()
                
                // All other requests allow access (we handle auth in controllers)
                .anyRequest().permitAll()
            )
            .formLogin(form -> form.disable()) // Disable default form login
            .httpBasic(basic -> basic.disable()) // Disable basic auth
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            .sessionManagement(session -> session
                .maximumSessions(1)
                .maxSessionsPreventsLogin(false)
            );
        
        return http.build();
    }
}

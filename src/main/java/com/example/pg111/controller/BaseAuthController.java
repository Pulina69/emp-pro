package com.example.pg111.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

public abstract class BaseAuthController {
    
    /**
     * Check if user is authenticated and has valid session
     */
    protected boolean isAuthenticated(HttpSession session) {
        Object username = session.getAttribute("username");
        Object role = session.getAttribute("role");
        return username != null && role != null;
    }
    
    /**
     * Check if user has required role access
     */
    protected boolean hasRoleAccess(HttpSession session, String requiredRole) {
        if (!isAuthenticated(session)) {
            return false;
        }
        
        String userRole = (String) session.getAttribute("role");
        
        // Admin has access to everything
        if ("Admin".equals(userRole)) {
            return true;
        }
        
        // Check specific role access
        return requiredRole.equals(userRole);
    }
    
    /**
     * Redirect to login if not authenticated
     */
    protected String redirectToLoginIfNotAuthenticated(HttpSession session, Model model) {
        if (!isAuthenticated(session)) {
            model.addAttribute("error", "Please log in to access this page");
            return "redirect:/";
        }
        return null;
    }
    
    /**
     * Check role access and redirect if unauthorized
     */
    protected String checkRoleAccessAndRedirect(HttpSession session, String requiredRole, Model model) {
        String loginRedirect = redirectToLoginIfNotAuthenticated(session, model);
        if (loginRedirect != null) {
            return loginRedirect;
        }
        
        if (!hasRoleAccess(session, requiredRole)) {
            model.addAttribute("error", "You don't have permission to access this page");
            return "redirect:/";
        }
        
        return null;
    }
    
    /**
     * Add user info to model for dashboard display
     */
    protected void addUserInfoToModel(HttpSession session, Model model) {
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        
        // First try to get employeeName from session (stored during login)
        String displayName = (String) session.getAttribute("employeeName");
        
        // If not found in session, fall back to username
        if (displayName == null || displayName.trim().isEmpty()) {
            displayName = (String) session.getAttribute("username");
        }
        
        model.addAttribute("employeeName", displayName);
    }
}
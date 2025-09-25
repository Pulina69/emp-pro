package com.example.pg111.controller;

import com.example.pg111.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;

@Controller
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/login")
	public RedirectView login(@RequestParam String username,
						  @RequestParam String password,
						  @RequestParam(required = false) String selectedRole) {
		
		AuthService.AuthenticationResult result = authService.authenticateWithValidation(username, password, selectedRole);
		
		if (!result.isSuccess()) {
			// Redirect back to login with error message
			return new RedirectView("/index.html?error=" + java.net.URLEncoder.encode(result.getMessage(), java.nio.charset.StandardCharsets.UTF_8));
		}
		
		// Login successful - redirect based on user's actual role
		String roleName = result.getUser().getRole() != null ? result.getUser().getRole().getName() : "";
		String target = switch (roleName.toLowerCase()) {
			case "admin" -> "/dashboard/admin_dashboard.html";
			case "hr" -> "/dashboard/hr_dashboard.html";
			case "it" -> "/dashboard/it_dashboard.html";
			case "employee" -> "/dashboard/employee_dashboard.html";
			case "finance" -> "/dashboard/finance_dashboard.html";
			case "management" -> "/dashboard/admin_dashboard.html"; // reuse admin dashboard
			default -> "/dashboard/admin_dashboard.html";
		};
		return new RedirectView(target);
	}

	// Simple JSON endpoint for debugging if needed
	@PostMapping("/api/login")
	@ResponseBody
	public ResponseEntity<?> apiLogin(@RequestParam String username, 
									 @RequestParam String password,
									 @RequestParam(required = false) String selectedRole) {
		
		AuthService.AuthenticationResult result = authService.authenticateWithValidation(username, password, selectedRole);
		
		if (!result.isSuccess()) {
			return ResponseEntity.status(401).body(Map.of("error", result.getMessage()));
		}
		
		return ResponseEntity.ok(Map.of(
			"message", "Login successful",
			"username", result.getUser().getUsername(),
			"role", result.getUser().getRole() != null ? result.getUser().getRole().getName() : null,
			"status", result.getUser().getStatus(),
			"employee", result.getUser().getEmployee() != null ? 
				result.getUser().getEmployee().getFirstName() + " " + result.getUser().getEmployee().getLastName() : null
		));
	}
}

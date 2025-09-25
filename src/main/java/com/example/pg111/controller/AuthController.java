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
		return authService.authenticate(username, password)
				.map(user -> {
					String roleName = user.getRole() != null ? user.getRole().getName() : "";
					// Ignore selectedRole entirely; always use role from DB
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
				})
				.orElseGet(() -> new RedirectView("/index.html")); // No error parameters
	}

	// Simple JSON endpoint for debugging if needed
	@PostMapping("/api/login")
	@ResponseBody
	public ResponseEntity<?> apiLogin(@RequestParam String username, @RequestParam String password) {
		return authService.authenticate(username, password)
				.<ResponseEntity<?>>map(user -> ResponseEntity.ok(Map.of(
						"username", user.getUsername(),
						"role", user.getRole() != null ? user.getRole().getName() : null
				)))
				.orElseGet(() -> ResponseEntity.status(401).body(Map.of("error", "Invalid credentials")));
	}
}

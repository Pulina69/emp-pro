package com.example.pg111.controller;

import com.example.pg111.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/login")
	public RedirectView login(@RequestParam String username,
						  @RequestParam String password,
						  @RequestParam(required = false) String selectedRole,
						  HttpServletResponse response,
						  HttpSession session) {
		
		AuthService.AuthenticationResult result = authService.authenticateWithValidation(username, password, selectedRole);
		
		if (!result.isSuccess()) {
			// Redirect back to login with error message
			return new RedirectView("/index.html?error=" + java.net.URLEncoder.encode(result.getMessage(), java.nio.charset.StandardCharsets.UTF_8));
		}
		
		// Login successful - redirect based on user's actual role
		String roleName = result.getUser().getRole() != null ? result.getUser().getRole().getName() : "";

		// Persist lightweight session data (until logout or server stop)
		session.setAttribute("username", result.getUser().getUsername());
		session.setAttribute("role", roleName);
		String employeeId = result.getUser().getEmployee() != null ? result.getUser().getEmployee().getId() : null;
		if (employeeId != null) {
			session.setAttribute("employeeId", employeeId);
		}

		// Set readable cookies for the static frontend (session cookies; cleared on logout)
		addCookie(response, "username", result.getUser().getUsername());
		addCookie(response, "role", roleName);
		if (employeeId != null) {
			addCookie(response, "employeeId", employeeId);
		} else {
			// ensure any previous cookie is cleared if this user has no employee
			clearCookie(response, "employeeId");
		}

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

	private void addCookie(HttpServletResponse response, String name, String value) {
		Cookie c = new Cookie(name, value);
		c.setPath("/");
		// Session cookie (no maxAge) so it lasts until browser close or explicit logout
		// Mark HttpOnly since we no longer need client-side JS to read it
		c.setHttpOnly(true);
		// Avoid issues with POST->Redirect flows
		// SameSite default is Lax in modern browsers; explicit API depends on container version
		response.addCookie(c);
	}

	private void clearCookie(HttpServletResponse response, String name) {
		Cookie c = new Cookie(name, "");
		c.setPath("/");
		c.setMaxAge(0);
		c.setHttpOnly(true);
		response.addCookie(c);
	}

	@GetMapping("/logout")
	public RedirectView logout(HttpSession session, HttpServletResponse response) {
		// Invalidate server session
		if (session != null) {
			session.invalidate();
		}
		// Clear relevant cookies
		clearCookie(response, "username");
		clearCookie(response, "role");
		clearCookie(response, "employeeId");
		return new RedirectView("/index.html");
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

	@GetMapping("/api/session/me")
	@ResponseBody
	public Map<String, Object> sessionInfo(HttpSession session, HttpServletRequest request) {
		String sUser = (String) session.getAttribute("username");
		String sRole = (String) session.getAttribute("role");
		String sEmp = (String) session.getAttribute("employeeId");
		String cUser = null, cEmp = null, jsid = null;
		if (request.getCookies() != null) {
			for (Cookie c : request.getCookies()) {
				if ("username".equals(c.getName())) cUser = c.getValue();
				if ("employeeId".equals(c.getName())) cEmp = c.getValue();
				if ("JSESSIONID".equalsIgnoreCase(c.getName())) jsid = c.getValue();
			}
		}
		return Map.of(
			"session", Map.of("username", sUser, "role", sRole, "employeeId", sEmp),
			"cookies", Map.of("username", cUser, "employeeId", cEmp, "JSESSIONID", jsid)
		);
	}
}

package com.example.pg111.service;

import com.example.pg111.model.User;
import com.example.pg111.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {

	private final UserRepository userRepository;

	public AuthService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Optional<User> authenticate(String username, String password) {
		Optional<User> userOpt = userRepository.findByUsernameAndPassword(username, password);
		
		if (userOpt.isPresent()) {
			User user = userOpt.get();
			
			// Check if account is active
			if (!"Active".equals(user.getStatus())) {
				return Optional.empty(); // Return empty if account is not active
			}
			
			// Update last login time
			user.setLastLogin(LocalDateTime.now());
			userRepository.save(user);
		}
		
		return userOpt;
	}

	public AuthenticationResult authenticateWithValidation(String username, String password, String selectedRole) {
		Optional<User> userOpt = userRepository.findByUsernameAndPassword(username, password);
		
		if (!userOpt.isPresent()) {
			return new AuthenticationResult(false, "Invalid username or password", null);
		}
		
		User user = userOpt.get();
		
		// Check if account is active
		if (!"Active".equals(user.getStatus())) {
			String message = "Inactive".equals(user.getStatus()) ? 
				"Your account is inactive. Please contact administrator." :
				"Your account is locked. Please contact administrator.";
			return new AuthenticationResult(false, message, null);
		}
		
		// Check if selected role matches user's actual role
		if (selectedRole != null && user.getRole() != null && 
			!selectedRole.equals(user.getRole().getName())) {
			return new AuthenticationResult(false, "Access denied. Invalid role selected.", null);
		}
		
		// Update last login time
		user.setLastLogin(LocalDateTime.now());
		userRepository.save(user);
		
		return new AuthenticationResult(true, "Login successful", user);
	}

	public static class AuthenticationResult {
		private final boolean success;
		private final String message;
		private final User user;
		
		public AuthenticationResult(boolean success, String message, User user) {
			this.success = success;
			this.message = message;
			this.user = user;
		}
		
		public boolean isSuccess() { return success; }
		public String getMessage() { return message; }
		public User getUser() { return user; }
	}
}

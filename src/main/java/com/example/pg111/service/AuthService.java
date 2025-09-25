package com.example.pg111.service;

import com.example.pg111.model.User;
import com.example.pg111.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

	private final UserRepository userRepository;

	public AuthService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public Optional<User> authenticate(String username, String password) {
		return userRepository.findByUsernameAndPassword(username, password);
	}
}

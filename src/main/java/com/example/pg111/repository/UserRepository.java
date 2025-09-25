package com.example.pg111.repository;

import com.example.pg111.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {
	Optional<User> findByUsernameAndPassword(String username, String password);
}

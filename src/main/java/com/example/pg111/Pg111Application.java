package com.example.pg111;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
@EnableTransactionManagement
public class Pg111Application {

	public static void main(String[] args) {
		SpringApplication.run(Pg111Application.class, args);
		System.out.println("==================================================");
		System.out.println("🚀 Employee Management System Started Successfully!");
		System.out.println("🌐 Application running at: http://localhost:8080");
		System.out.println("🔧 Database Test: http://localhost:8080/api/test/connection");
		System.out.println("📊 Dashboard: http://localhost:8080/dashboard");
		System.out.println("👤 Login: admin / admin123");
		System.out.println("==================================================");
	}
}
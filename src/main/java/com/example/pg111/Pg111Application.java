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

		System.out.println("📋 DEMO LOGIN CREDENTIALS:");
		System.out.println("==================================================");
		System.out.println("👨‍💼 ADMIN        -> Username: pulina      | Password: password  | Role: Admin");
		System.out.println("👥 HR            -> Username: chandunma   | Password: password  | Role: HR");
		System.out.println("💻 IT            -> Username: danush      | Password: password  | Role: IT");
		System.out.println("💰 FINANCE       -> Username: imasha      | Password: password  | Role: Finance");
		System.out.println("📊 MANAGEMENT    -> Username: tharsha     | Password: password  | Role: Management");
		System.out.println("🏢 EMPLOYEE      -> Username: minosh      | Password: password  | Role: Employee");
		System.out.println();
        System.out.println("==================================================");
        System.out.println("🚀 Employee Management System Started Successfully!");
        System.out.println("🌐 Application running at: http://localhost:8080");
        System.out.println("==================================================");
        System.out.println();
	}
}
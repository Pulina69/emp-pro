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
		System.out.println("==================================================");
		System.out.println();
		System.out.println("📋 DEMO LOGIN CREDENTIALS:");
		System.out.println("==================================================");
		System.out.println("👨‍💼 ADMIN ACCOUNTS:");
		System.out.println("   Username: admin          | Password: admin123         | Role: Admin");
		System.out.println();
		System.out.println("👥 HR DEPARTMENT:");
		System.out.println("   Username: hr.manager      | Password: hr2024!          | Role: HR");
		System.out.println("   Username: hr.assistant    | Password: assist123        | Role: HR");
		System.out.println();
		System.out.println("💻 IT DEPARTMENT:");
		System.out.println("   Username: it.manager      | Password: itboss123        | Role: IT");
		System.out.println("   Username: dev.senior      | Password: developer1       | Role: IT");
		System.out.println("   Username: dev.fullstack   | Password: fullstack99      | Role: IT");
		System.out.println("   Username: dev.junior      | Password: junior123        | Role: IT");
		System.out.println("   Username: devops          | Password: devops123        | Role: IT");
		System.out.println();
		System.out.println("💰 FINANCE DEPARTMENT:");
		System.out.println("   Username: finance.manager | Password: finance2024      | Role: Finance");
		System.out.println("   Username: accountant      | Password: account123       | Role: Finance");
		System.out.println("   Username: accountant.jr   | Password: junior456        | Role: Finance");
		System.out.println();
		System.out.println("📊 MANAGEMENT:");
		System.out.println("   Username: sales.manager   | Password: sales2024!       | Role: Management");
		System.out.println();
		System.out.println("🏢 EMPLOYEES:");
		System.out.println("   Username: sales.rep       | Password: salesrep1        | Role: Employee");
		System.out.println("   Username: sales.rep2      | Password: salesrep2        | Role: Employee");
		System.out.println("   Username: marketing       | Password: marketing1       | Role: Employee");
		System.out.println();
		System.out.println("🎯 RECRUITMENT:");
		System.out.println("   Note: Recruitment role users can be created through HR module");
		System.out.println("==================================================");
		System.out.println("💡 TIP: Use the role dropdown on login page to select your access level");
		System.out.println("🔐 Each role provides different dashboard access and permissions");
		System.out.println("==================================================");
	}
}
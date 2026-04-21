package com.moneymanager.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class MoneyManagerApiApplication {
	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(MoneyManagerApiApplication.class);
		Environment env = app.run(args).getEnvironment();

		String port = env.getProperty("server.port");
		String isProduction = env.getProperty("spring.profiles.active");

		System.out.println("🚀 Money Manager API is running on port: " + port);
		System.out.println("📊 Environment: " + (isProduction != null ? isProduction : "development"));
		System.out.println("📊 API Endpoints:");
		System.out.println("   - GET    /api/transactions");
		System.out.println("   - POST   /api/transactions");
		System.out.println("   - GET    /api/transactions/summary");
		System.out.println("   - PUT    /api/transactions/{id}");
		System.out.println("   - DELETE /api/transactions/{id}");
	}
}
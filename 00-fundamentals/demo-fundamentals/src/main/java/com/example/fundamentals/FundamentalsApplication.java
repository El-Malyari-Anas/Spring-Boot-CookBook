package com.example.fundamentals;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class FundamentalsApplication {

	public static void main(String[] args) {
		SpringApplication.run(FundamentalsApplication.class, args);
	}
}

@Component
class GreetingRunner implements CommandLineRunner {

	private final String appName;

    // Constructor Injection (Best Practice)
	public GreetingRunner(@Value("${app.name}") String appName) {
		this.appName = appName;
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("----------------------------------------");
		System.out.println("Application Started: " + appName);
		System.out.println("Spring Boot Auto-configuration is working!");
		System.out.println("----------------------------------------");
	}
}

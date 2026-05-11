package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.Repository", "com.example.demo"})
public class SplitwiseAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseAppApplication.class, args);
	}

}
package com.example.textile_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TextileApiApplication {

	public static void main(String[] args) {
		System.out.println("Starting Textile API Application...");
		SpringApplication.run(TextileApiApplication.class, args);
	}

}

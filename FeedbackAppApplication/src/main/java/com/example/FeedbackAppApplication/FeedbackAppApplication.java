package com.example.FeedbackAppApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

// @SpringBootApplication includes @ComponentScan by default
// It will scan for @Component, @Service, @Repository, @Controller annotations
@SpringBootApplication
@ComponentScan(basePackages = "com.example.FeedbackAppApplication") // Explicit scanning
public class FeedbackAppApplication {

    public static void main(String[] args) {
        System.out.println("Starting Spring Boot Application...");
        System.out.println("Spring IoC Container will scan for beans and manage dependencies");
        
        SpringApplication.run(FeedbackAppApplication.class, args);
        
        System.out.println("Application started successfully!");
        System.out.println("Spring IoC Container has created and wired all beans");
    }
}
package com.example.requestscopeexercise;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RequestScopeExerciseApplication implements CommandLineRunner {

    public RequestScopeExerciseApplication() {
    }

    public static void main(String[] args) {
        SpringApplication.run(RequestScopeExerciseApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("\n=== REQUEST SCOPE EXERCISE ===");
        System.out.println("Each HTTP request will create a new RequestTrace instance");
        System.out.println("\n=== AVAILABLE ENDPOINTS ===");
        System.out.println("GET http://localhost:8080/test");
        System.out.println("GET http://localhost:8080/request-id");
        System.out.println("GET http://localhost:8080/request-info");
        System.out.println("GET http://localhost:8080/proxy-demo");
        System.out.println("GET http://localhost:8080/multiple-calls");
        System.out.println("\n=== APPLICATION READY ===\n");
        System.out.println("💡 Try refreshing /request-id multiple times to see different IDs!");
    }
}
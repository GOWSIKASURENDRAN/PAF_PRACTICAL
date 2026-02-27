package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Root endpoint
    @GetMapping("/")
    public String root() {
        return "Welcome to Spring Boot!";
    }

    // Custom Greet endpoint
    @GetMapping({"/greet", "/greet/{name}"})
    public String greet(
            @PathVariable(required = false) String name,
            @RequestParam(value = "message", required = false) String message) {

        // Default name if not provided
        if (name == null) {
            name = "Guest";
        }

        // Default message if not provided
        if (message == null || message.isEmpty()) {
            message = "Welcome to Spring Boot!";
        }

        return "Hello " + name + "! " + message;
    }
}
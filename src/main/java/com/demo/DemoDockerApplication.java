package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoDockerApplication {

    @GetMapping("/message")
    public String getMessage() {
        return "Welcome to session";
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoDockerApplication.class, args);
    }
}
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {
        "com.example.demo.users.repository",
        "com.example.demo.patients.repository",
        "com.example.demo.evaluations.repository"
})
@EnableMongoRepositories(basePackages = "com.example.demo.pruebas.repository")
public class AutismBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutismBackendApplication.class, args);
    }

}

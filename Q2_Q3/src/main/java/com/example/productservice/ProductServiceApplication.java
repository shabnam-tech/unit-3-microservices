package com.example.productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Product Service.
 *
 * Three-tier architecture:
 *  1. Presentation / API layer  -> controller package (REST controllers, DTOs)
 *  2. Application / Domain layer -> service package (business logic, entities)
 *  3. Data layer                 -> repository package (Spring Data JPA)
 */
@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }
}

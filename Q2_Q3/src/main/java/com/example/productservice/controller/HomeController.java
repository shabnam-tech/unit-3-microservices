package com.example.productservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "service", "product-service",
                "status", "UP",
                "api", "/api/v1/products",
                "h2-console", "/h2-console",
                "docs", "See README.md for full endpoint list"
        );
    }
}

package com.stacklab.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiRootController {

    @GetMapping("/")
    public Map<String, String> root() {
        return Map.of(
                "service", "Stacklab Technologies API",
                "status", "running",
                "health", "/actuator/health",
                "documentation", "/swagger-ui.html");
    }
}

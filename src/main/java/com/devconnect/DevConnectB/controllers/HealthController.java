package com.devconnect.DevConnectB.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HealthController {

    // Simple check that the server is running
    @GetMapping("/health")
    public String health() {
        return "DevConnect backend is up and running!";
    }

    // Returns service info as JSON (Jackson converts the Map to JSON automatically)
    @GetMapping("/api/v1/status")
    public Map<String, Object> status() {
        Map<String, Object> status = new LinkedHashMap<>(); // keeps keys in insertion order
        status.put("service", "DevConnect");
        status.put("status", "Running");
        status.put("version", "1.0.0");
        status.put("timestamp", LocalDateTime.now().toString());
        return status;
    }
}
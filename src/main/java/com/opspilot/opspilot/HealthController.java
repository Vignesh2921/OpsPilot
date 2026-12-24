package com.opspilot.opspilot;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> checkHealth() {

        Map<String, String> response = new HashMap<>();

        response.put("status", "UP");
        response.put("application", "OpsPilot");
        response.put("message", "Application is running successfully");

        return response;
    }
}
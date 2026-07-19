package com.sms.sms_backend.core.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class WelcomeController {

    @Value("${server.port:8080}")
    private String serverPort;

    @GetMapping("/")
    public Map<String, Object> welcome() {
        return Map.of(
                "message", "Welcome to SMS Backend",
                "status", "running",
                "port", serverPort,
                "databaseHealth", "/api/database/health",
                "tables", "/api/database/tables",
                "allData", "/api/database/all");
    }


    @GetMapping("/api")
    public String hello(){
        return "<h1> Hello from SMS Backend API! </h1>";
    }
}

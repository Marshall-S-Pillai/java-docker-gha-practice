package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "message", "Hello from Java + Docker + GitHub Actions!",
                "timestamp", Instant.now().toString(),
                "status", "running"
        );
    }

    @GetMapping("/hello")
    public Map<String, String> hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return Map.of(
                "greeting", "Hello, " + name + "!",
                "from", "Spring Boot on Docker"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}

package com.example.demo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api")
@Tag(name = "Hello API", description = "Greeting endpoints")
public class HelloApiController {

    @GetMapping("/hello")
    @Operation(summary = "Primary hello endpoint")
    public ResponseEntity<Map<String, String>> hello() {
        return ResponseEntity.ok(Map.of(
            "status", "success",
            "message", "Hello, Spring Boot!",
            "endpoint", "/api/hello"
        ));
    }

    @GetMapping("/hello/second")
    @Operation(summary = "Second hello endpoint")
    public ResponseEntity<Map<String, String>> secondHello() {
        return ResponseEntity.ok(Map.of(
            "status", "success",
            "message", "Hello from the second endpoint!",
            "endpoint", "/api/hello/second"
        ));
    }
}
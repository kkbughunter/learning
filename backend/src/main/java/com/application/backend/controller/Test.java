package com.application.backend.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Test {
    @GetMapping("/email")
    public ResponseEntity<Map<String, String>> getEmail(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(Map.of("email", email));
    }
}

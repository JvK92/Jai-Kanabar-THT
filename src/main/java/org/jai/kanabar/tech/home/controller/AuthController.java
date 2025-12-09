package org.jai.kanabar.tech.home.controller;

import lombok.RequiredArgsConstructor;
import org.jai.kanabar.tech.home.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;

    // "Fake" login endpoint for testing
    @PostMapping("/login/{userId}")
    public ResponseEntity<Map<String, String>> generateToken(@PathVariable String userId) {
        String token = jwtService.generateToken(userId);
        return ResponseEntity.ok(Map.of("token", token));
    }
}
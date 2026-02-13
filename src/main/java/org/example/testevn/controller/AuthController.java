package org.example.testevn.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.example.testevn.dtos.LoginRequest;
import org.example.testevn.dtos.RegisterRequest;
import org.example.testevn.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        String msg = authService.register(req);
        return ResponseEntity.ok(Map.of("message", msg));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req, HttpServletRequest request) {
        String msg = authService.login(req, request);
        return ResponseEntity.ok(Map.of("message", msg));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        String msg = authService.logout(request);
        return ResponseEntity.ok(Map.of("message", msg));
    }
}

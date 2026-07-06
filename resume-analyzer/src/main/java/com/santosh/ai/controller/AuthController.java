package com.santosh.ai.controller;

import org.springframework.web.bind.annotation.*;

import com.santosh.ai.dto.*;
import com.santosh.ai.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(
            AuthService service) {

        this.service = service;
    }

    @PostMapping("/register")
    public AuthResponse register(
            @RequestBody RegisterRequest request) {

        return new AuthResponse(
                service.register(request));
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        return new AuthResponse(
                service.login(request));
    }
}

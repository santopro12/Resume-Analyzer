package com.santosh.ai.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.santosh.ai.dto.*;
import com.santosh.ai.entity.User;
import com.santosh.ai.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.santosh.ai.security.JwtService;
@Service
public class AuthService {
	
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository repository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public String register(RegisterRequest request) {

        User user = new User();

        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(
                passwordEncoder.encode(request.password()));

        repository.save(user);
        user.setRole("USER");
        return "User Registered Successfully";
    }

    public String login(
            LoginRequest request) {

        User user = repository
                .findByEmail(request.email())
                .orElse(null);

        if (user == null) {

            return "User Not Found";
        }

        if (!passwordEncoder.matches(
                request.password(),
                user.getPassword())) {

            return "Invalid Password";
        }

        return jwtService.generateToken(
                user.getEmail());
    }
}
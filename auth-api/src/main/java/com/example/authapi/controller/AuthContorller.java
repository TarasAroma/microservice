package com.example.authapi.controller;

import com.example.authapi.DTO.AuthRequest;
import com.example.authapi.DTO.AuthResponse;
import com.example.authapi.DTO.RegisterRequest;
import com.example.authapi.Entity.Users;
import com.example.authapi.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthContorller {
    private final AuthService authService;

    public AuthContorller(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid  @RequestBody RegisterRequest request){
        Users user = authService.register(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse(null, user.getId(), user.getEmail(), "User registered successfully!"));
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request){
        String token = authService.login(request);
        Users user = authService.findByEmail(request.getEmail());
        return ResponseEntity.ok(new AuthResponse(token,user.getId(), user.getEmail(), "Login successful!"));
    }
}

package com.example.authapi.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class AuthResponse {
    private String token;
    private UUID userId;
    @Email
    @NotBlank
    private String email;
    private String massage;

    public AuthResponse(String token, UUID userId, String email,String message) {
        this.token = token;
        this.userId = userId;
        this.email = email;
        this.massage = message;
    }

    public String getMassage() {
        return massage;
    }

    public void setMassage(String massage) {
        this.massage = massage;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

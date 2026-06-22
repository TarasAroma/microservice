package com.example.authapi.service;

import com.example.authapi.DTO.AuthRequest;
import com.example.authapi.DTO.RegisterRequest;
import com.example.authapi.Entity.Users;
import com.example.authapi.Entity.UsersRepository;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UsersRepository usersRepository, PasswordEncoder passwordEncoder, JWTService jwtService, AuthenticationManager authenticationManager) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }
    @Transactional
    public Users register(@NonNull RegisterRequest request){
        if(usersRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException();
        }
        Users user = new Users();
        user.setEmail(request.getEmail());        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        return usersRepository.save(user);
    }

    public String login(@NonNull AuthRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        Users user = usersRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException());

        return jwtService.generateToken(user.getEmail());

    }
    public Users findByEmail(String email){
        return usersRepository.findByEmail(email).orElseThrow(() -> new RuntimeException());
    }

}

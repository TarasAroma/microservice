package com.example.authapi.controller;

import com.example.authapi.DTO.ProcessRequest;
import com.example.authapi.DTO.ProcessResponse;
import com.example.authapi.service.ProcessService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/process")
public class ProcessController {
    private final ProcessService processService;

    public ProcessController(ProcessService processService) {
        this.processService = processService;
    }

    @PostMapping
    public ResponseEntity<ProcessResponse> processData(
            @Valid @RequestBody ProcessRequest request,
            Authentication authentication) {

        String username = ((UserDetails) authentication.getPrincipal()).getUsername();

        ProcessResponse response = processService.processData(request.getText(), username);

        return ResponseEntity.ok(response);
    }
}

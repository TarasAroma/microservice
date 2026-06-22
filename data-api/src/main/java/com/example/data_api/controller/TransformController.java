package com.example.data_api.controller;

import com.example.data_api.DTO.TransformRequest;
import com.example.data_api.DTO.TransformResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TransformController {
    @PostMapping("/transform")
    public ResponseEntity<TransformResponse> transform(@Valid @RequestBody TransformRequest request){
        String result = request.getText().toUpperCase();
        return ResponseEntity.ok(new TransformResponse(result));
    }

}

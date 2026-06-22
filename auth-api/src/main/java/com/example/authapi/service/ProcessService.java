package com.example.authapi.service;

import com.example.authapi.DTO.ProcessResponse;
import com.example.authapi.Entity.ProcessingLog;
import com.example.authapi.Entity.ProcessingLogRepository;
import com.example.authapi.Entity.Users;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ProcessService {
    private final ProcessingLogRepository repository;
    private final AuthService authService;
    private final RestTemplate restTemplate;
    @Value("${service.b.url}")
    private String serviceBUrl;
    @Value("${internal.secret}")
    private String internalSecret;

    public ProcessService(ProcessingLogRepository repository, AuthService authService, RestTemplate restTemplate) {
        this.repository = repository;
        this.authService = authService;
        this.restTemplate = restTemplate;

    }
    @Transactional
    public ProcessResponse processData(String text, String email){
        try{
            Users users = authService.findByEmail(email);
            UUID userId = users.getId();

            TransformRequest transformRequest = new TransformRequest(text);

            HttpHeaders httpHeaders = new HttpHeaders();
            httpHeaders.add("X-INTERNAL-SECRET", internalSecret);
            httpHeaders.add("Content-type","application/json");

            HttpEntity<TransformRequest> requestHttpEntity = new HttpEntity<>(transformRequest,httpHeaders);

            ResponseEntity<TransformResponse> response = restTemplate.exchange(
                    serviceBUrl + "/api/transform",
                    HttpMethod.POST,
                    requestHttpEntity,
                    TransformResponse.class
            );


            TransformResponse transformResponse = response.getBody();

            ProcessingLog log = new ProcessingLog();
            log.setUserId(userId);
            log.setCreateAt(LocalDateTime.now());
            log.setInputText(text);
            log.setOutputText(transformResponse != null ? transformResponse.getResult() : "No result");

            ProcessingLog savedLog = repository.save(log);

            return new ProcessResponse(
                    savedLog.getUserId(),
                    text,
                    transformResponse != null ? transformResponse.getResult() : "Error",
                    "Data processed successfully"
            );
        }catch (Exception e) {
            throw new RuntimeException("Failed to process data: " + e.getMessage());
        }
    }

    private static class TransformRequest {
        private String text;

        public TransformRequest(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    private static class TransformResponse {
        private String result;

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
        }
    }
}

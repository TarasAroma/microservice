package com.example.authapi.DTO;

import java.util.UUID;

public class ProcessResponse {
    private UUID userId;
    private String originalData;
    private String transformedData;
    private String message;

    public ProcessResponse(UUID userId, String originalData, String transformedData, String message) {
        this.originalData = originalData;
        this.transformedData = transformedData;
        this.message = message;
        this.userId = userId;

    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getOriginalData() {
        return originalData;
    }

    public void setOriginalData(String originalData) {
        this.originalData = originalData;
    }

    public String getTransformedData() {
        return transformedData;
    }

    public void setTransformedData(String transformedData) {
        this.transformedData = transformedData;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

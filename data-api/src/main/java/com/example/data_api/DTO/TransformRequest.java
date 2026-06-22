package com.example.data_api.DTO;

import jakarta.validation.constraints.NotBlank;

public class TransformRequest {
    @NotBlank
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

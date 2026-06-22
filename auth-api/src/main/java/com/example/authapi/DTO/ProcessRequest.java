package com.example.authapi.DTO;

import jakarta.validation.constraints.NotBlank;

public class ProcessRequest {
    @NotBlank
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

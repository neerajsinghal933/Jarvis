package com.ai.jarvis.dto;

public record OllamaRequest(
        String model,
        String system,
        String prompt,
        Boolean stream
) {
}
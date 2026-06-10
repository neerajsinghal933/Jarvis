package com.ai.jarvis.dto;

public record AgentResponse(
        String tool,
        String response
) {
}
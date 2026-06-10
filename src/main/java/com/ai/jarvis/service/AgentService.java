package com.ai.jarvis.service;

import com.ai.jarvis.dto.ToolDecision;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AgentService {

    private final OllamaService ollamaService;

    public ToolDecision decide(
            String message
    ) {

        return ollamaService
                .decideTool(message);
    }

    public String chat(
            String message
    ) {

        return ollamaService
                .ask(message);
    }

    public String summarize(
            String userRequest,
            String tool,
            String toolResult
    ) {

        return ollamaService.summarizeToolResult(
                userRequest,
                tool,
                toolResult
        );
    }
}
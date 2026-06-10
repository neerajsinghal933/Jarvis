package com.ai.jarvis.service;

import com.ai.jarvis.dto.OllamaRequest;
import com.ai.jarvis.dto.ToolDecision;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class OllamaService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper =
            new ObjectMapper();

    public String ask(String prompt) {

        String systemPrompt = """
                You are Jarvis.

                Rules:
                - Never reveal your reasoning.
                - Never show chain of thought.
                - Never explain how you arrived at an answer.
                - Return only the final answer.
                - Be concise unless asked for details.
                """;

        OllamaRequest request = new OllamaRequest(
                "qwen3:4b",
                systemPrompt,
                prompt,
                false
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<OllamaRequest> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(
                        "http://localhost:11434/api/generate",
                        entity,
                        Map.class
                );

        if (response.getBody() == null) {
            return "No response received from Ollama";
        }

        return (String) response.getBody().get("response");
    }

    public ToolDecision decideTool(
            String userMessage
    ) {

        String prompt = """
            You are a tool router.

            Available tools:

            CHAT
            READ_FILE
            LIST_DIRECTORY
            SEARCH_TEXT
            EXECUTE_COMMAND
            OPEN_APP
            OPEN_FOLDER
            OPEN_URL
            SAVE_MEMORY
            GET_MEMORY
            LIST_MEMORIES
            DELETE_MEMORY
    
            Return ONLY JSON.

            Examples:

            User:
            Read file /tmp/test.txt

            Response:
            {
              "tool":"READ_FILE",
              "argument":"/tmp/test.txt"
            }

            User:
            List folder /Users

            Response:
            {
              "tool":"LIST_DIRECTORY",
              "argument":"/Users"
            }

            User:
            What is Flutter?

            Response:
            {
              "tool":"CHAT",
              "argument":"What is Flutter?"
            }
            
            User:
            Open VS Code
            
            Response:
            {
              "tool":"OPEN_APP",
              "argument":"Visual Studio Code"
            }
            
            User:
            Open Chrome
            
            Response:
            {
              "tool":"OPEN_APP",
              "argument":"Google Chrome"
            }
            
            User:
            Open my Desktop folder
            
            Response:
            {
              "tool":"OPEN_FOLDER",
              "argument":"/Desktop"
            }
            
            User:
            Open LinkedIn
            
            Response:
            {
              "tool":"OPEN_URL",
              "argument":"https://linkedin.com"
            }
            
            User:
            Remember that coffee_project=/Users/neerajsinghal/Desktop/Projects/Coffee App/Coffee-Beans
            
            Response:
            {
              "tool":"SAVE_MEMORY",
              "argument":"coffee_project=/Users/neerajsinghal/Desktop/Projects/Coffee App/Coffee-Beans"
            }
            
            User:
            Remember that aws_service=brewlogue
            
            Response:
            {
              "tool":"SAVE_MEMORY",
              "argument":"aws_service=brewlogue"
            }
            
            User:
            What is my coffee_project?
            
            Response:
            {
              "tool":"GET_MEMORY",
              "argument":"coffee_project"
            }
            
            User:
            Forget coffee_project
            
            Response:
            {
              "tool":"DELETE_MEMORY",
              "argument":"coffee_project"
            }
            
            User:
            What do you remember?
            
            Response:
            {
              "tool":"LIST_MEMORIES",
              "argument":"all"
            }

            User:
            %s
            """.formatted(userMessage);

        String response = ask(prompt);

        try {

            return mapper.readValue(
                    response,
                    ToolDecision.class
            );

        } catch (Exception e) {

            return new ToolDecision(
                    "CHAT",
                    userMessage
            );
        }
    }

    public String summarizeToolResult(
            String userRequest,
            String tool,
            String toolResult
    ) {

        String prompt = """
            You are Jarvis.

            The user asked:

            %s

            A tool was executed.

            Tool:
            %s

            Tool Result:
            %s

            Explain the result naturally and helpfully.

            Do not mention JSON.
            Do not mention internal implementation.
            """.formatted(
                userRequest,
                tool,
                toolResult
        );

        return ask(prompt);
    }
}
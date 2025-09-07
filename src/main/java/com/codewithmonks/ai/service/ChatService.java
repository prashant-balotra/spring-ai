package com.codewithmonks.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    // Using Java 21 text blocks and pattern matching
    public String generateSimpleResponse(String userMessage) {
        return chatClient.prompt()
                .user(userMessage)
                .call()
                .content();
    }

    public Flux<String> generateStreamingResponse(String userMessage) {
        return chatClient.prompt()
                .user(userMessage)
                .stream()
                .content();
    }

    // Enhanced with Java 21 switch expressions
    public String generateResponseWithContext(String userMessage, String context) {
        var systemPrompt = switch (context.toLowerCase()) {
            case "creative" -> """
                You are a creative writing assistant. 
                Provide imaginative and artistic responses.
                """;
            case "technical" -> """
                You are a technical expert.
                Provide precise, factual, and detailed responses.
                """;
            case "casual" -> """
                You are a friendly conversational partner.
                Keep responses casual and engaging.
                """;
            default -> """
                You are a helpful AI assistant.
                Provide balanced and informative responses.
                """;
        };

        return chatClient.prompt()
                .system(systemPrompt)
                .user(userMessage)
                .call()
                .content();
    }

    // Using records and pattern matching for structured responses
    public record ChatRequest(String message, String style, Map<String, Object> parameters) {}

    public String generateAdvancedResponse(ChatRequest request) {
        var template = new PromptTemplate("""
            Generate a response in {style} style for: {message}
            
            Additional context: {context}
            """);

        var context = request.parameters().getOrDefault("context", "general conversation");

        return chatClient.prompt(template.create(Map.of(
                        "message", request.message(),
                        "style", request.style(),
                        "context", context
                )))
                .call()
                .content();
    }
}

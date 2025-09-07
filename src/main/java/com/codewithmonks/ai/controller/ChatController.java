package com.codewithmonks.ai.controller;

import com.codewithmonks.ai.service.ChatService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/simple")
    public Map<String, String> simpleChat(@RequestBody Map<String, String> request) {
        var userMessage = request.get("message");
        var response = chatService.generateSimpleResponse(userMessage);
        return Map.of("response", response);
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamChat(@RequestBody Map<String, String> request) {
        var userMessage = request.get("message");
        return chatService.generateStreamingResponse(userMessage);
    }

    @PostMapping("/context")
    public Map<String, String> chatWithContext(@RequestBody Map<String, String> request) {
        var userMessage = request.get("message");
        var context = request.getOrDefault("context", "general");

        var response = chatService.generateResponseWithContext(userMessage, context);
        return Map.of("response", response);
    }

    // Using virtual threads for async processing
    @PostMapping("/async")
    public CompletableFuture<Map<String, String>> asyncChat(@RequestBody Map<String, String> request) {
        return CompletableFuture.supplyAsync(() -> {
            var userMessage = request.get("message");
            var response = chatService.generateSimpleResponse(userMessage);
            return Map.of("response", response);
        });
    }
}

package com.codewithmonks.ai.controller;

import com.codewithmonks.ai.model.PoetryResponse;
import com.codewithmonks.ai.service.PoetryService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/poetry")
@CrossOrigin(origins = "*")
public class PoetryController {

    private final PoetryService poetryService;

    public PoetryController(PoetryService poetryService) {
        this.poetryService = poetryService;
    }

    @PostMapping("/generate")
    public PoetryResponse generatePoetry(@RequestBody Map<String, String> request) {
        String topic = request.get("topic");
        String style = request.getOrDefault("style", "free verse");

        return poetryService.generatePoetry(topic, style);
    }

    @PostMapping("/generate-async")
    public CompletableFuture<PoetryResponse> generatePoetryAsync(@RequestBody Map<String, String> request) {
        String topic = request.get("topic");
        String style = request.getOrDefault("style", "free verse");

        return poetryService.generatePoetryAsync(topic, style);
    }

    @PostMapping("/styled")
    public Map<String, String> generateStyledPoetry(@RequestBody Map<String, String> request) {
        String topic = request.get("topic");
        String style = request.getOrDefault("style", "free verse");

        String poem = poetryService.generateStyledPoetry(topic, style);
        return Map.of("poem", poem, "topic", topic, "style", style);
    }

    @PostMapping("/simple")
    public Map<String, String> generateSimplePoetry(@RequestBody Map<String, String> request) {
        String topic = request.get("topic");
        String poem = poetryService.generateStyledPoetry(topic, "free verse");
        return Map.of("poem", poem);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "Poetry service is running!");
    }
}

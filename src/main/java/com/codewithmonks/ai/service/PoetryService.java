package com.codewithmonks.ai.service;

import com.codewithmonks.ai.model.PoetryResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
public class PoetryService {

    private final ChatClient chatClient;

    public PoetryService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    // Using Java 21 text blocks and virtual threads
    public CompletableFuture<PoetryResponse> generatePoetryAsync(String topic, String style) {
        return CompletableFuture.supplyAsync(() -> {
            var outputConverter = new BeanOutputConverter<>(PoetryResponse.class);

            var promptText = """
                Write a {style} poem about {topic}.
                The poem should be creative and engaging.
                Make it memorable and emotionally resonant.
                
                {format}
                """;

            var promptTemplate = new PromptTemplate(promptText);

            return chatClient.prompt(promptTemplate.create(Map.of(
                            "topic", topic,
                            "style", style,
                            "format", outputConverter.getFormat()
                    )))
                    .call()
                    .entity(PoetryResponse.class);
        });
    }

    public PoetryResponse generatePoetry(String topic, String style) {
        return generatePoetryAsync(topic, style).join();
    }

    // Enhanced with pattern matching for different poetry styles
    public String generateStyledPoetry(String topic, String style) {
        var stylePrompt = switch (style.toLowerCase()) {
            case "haiku" -> """
                Write a traditional haiku about {topic}.
                Follow the 5-7-5 syllable pattern.
                Capture a moment in nature or emotion.
                """;
            case "sonnet" -> """
                Write a Shakespearean sonnet about {topic}.
                Follow the ABAB CDCD EFEF GG rhyme scheme.
                Include 14 lines with iambic pentameter.
                """;
            case "limerick" -> """
                Write a humorous limerick about {topic}.
                Follow the AABBA rhyme scheme.
                Make it playful and witty.
                """;
            default -> """
                Write a free verse poem about {topic}.
                Focus on imagery and emotion.
                Let the natural rhythm guide the lines.
                """;
        };

        var template = new PromptTemplate(stylePrompt);

        return chatClient.prompt(template.create(Map.of("topic", topic)))
                .call()
                .content();
    }
}

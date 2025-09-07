package com.codewithmonks.ai.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record PoetryResponse(
        @JsonPropertyDescription("The title of the poem") String title,
        @JsonPropertyDescription("The poem content") String poem,
        @JsonPropertyDescription("The style/genre of the poem") String style,
        @JsonPropertyDescription("Number of lines in the poem") int lineCount
) {}

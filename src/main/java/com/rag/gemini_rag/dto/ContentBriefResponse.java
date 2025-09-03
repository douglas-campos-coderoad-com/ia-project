package com.rag.gemini_rag.dto;

import lombok.Builder;

import java.util.List;

public record ContentBriefResponse(
        String postBody,

        // Feature #2: High-Engagement Captions
        String caption,
        List<String> hashtags,

        // Feature #6: Visual Concept Generation
        String visualConcept,

        // Feature #7: Transparent Reasoning Module
        Reasoning reasoning
) {
    @Builder
    public ContentBriefResponse {}
}

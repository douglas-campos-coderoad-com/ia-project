package com.rag.gemini_rag.dto;

import lombok.Builder;

public record Reasoning(
        String summary,
        // Feature #3: Foundational Post Library
        String postTypeSelection,
        // Feature #4: Brand Voice & Tone Alignment
        String toneAlignment,
        // Feature #5: Factual Grounding Engine
        String factualGrounding,
        String contentStrategy,
        String visualStrategy
) {
    @Builder
    public Reasoning {}
}

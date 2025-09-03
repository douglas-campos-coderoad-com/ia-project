package com.rag.gemini_rag.dto;

import com.rag.gemini_rag.enums.PostType;
import lombok.Builder;

import java.util.List;

public record AnalyzedPromptContext(
        PostType identifiedPostType,

        // Característica #4: Alineación con Voz y Tono de Marca
        String identifiedTone,

        // Característica #5: Motor de Fundamentación Factual
        List<String> keyFacts,

        // Parte de la Característica #7: Razonamiento Transparente
        String analysisJustification
) {
    @Builder
    public AnalyzedPromptContext {}
}

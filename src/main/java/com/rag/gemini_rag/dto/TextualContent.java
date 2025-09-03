package com.rag.gemini_rag.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TextualContent {
    // Característica #1: Generación de Texto Central
    private String postBody;

    // Característica #2: Captions de Alto Engagement
    private String caption;
    private List<String> hashtags;

    // Parte de la Característica #7: Razonamiento Transparente
    private String contentJustification;
}

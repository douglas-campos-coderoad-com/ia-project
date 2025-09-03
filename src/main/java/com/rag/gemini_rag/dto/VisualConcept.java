package com.rag.gemini_rag.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VisualConcept {
    // Característica #6: Generación de Concepto Visual
    private String conceptDescription;

    // Parte de la Característica #7: Razonamiento Transparente
    private String visualJustification;
}

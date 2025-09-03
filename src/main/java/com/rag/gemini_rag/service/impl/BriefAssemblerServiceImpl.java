package com.rag.gemini_rag.service.impl;

import com.rag.gemini_rag.dto.AnalyzedPromptContext;
import com.rag.gemini_rag.dto.ContentBriefResponse;
import com.rag.gemini_rag.dto.Reasoning;
import com.rag.gemini_rag.dto.TextualContent;
import com.rag.gemini_rag.dto.VisualConcept;
import com.rag.gemini_rag.service.IBriefAssemblerService;
import org.springframework.stereotype.Service;

@Service
public class BriefAssemblerServiceImpl implements IBriefAssemblerService {

    @Override
    public ContentBriefResponse assemble(AnalyzedPromptContext context, TextualContent textContent, VisualConcept visualConcept) {

        // Construye el objeto de razonamiento combinando las justificaciones de cada paso.
        Reasoning reasoning = Reasoning.builder()
                .summary("This brief was generated based on a strategic analysis of the initial prompt to maximize engagement and align with brand objectives.")
                .postTypeSelection(context.analysisJustification())
                .toneAlignment("The brand tone was identified as '" + context.identifiedTone() + "'. This tone has been applied throughout the copy.")
                .factualGrounding("The content is grounded on the following key facts extracted from the prompt: " + String.join(", ", context.keyFacts()))
                .contentStrategy(textContent.getContentJustification())
                .visualStrategy(visualConcept.getVisualJustification())
                .build();

        // Construye la respuesta final del brief de contenido.
        return ContentBriefResponse.builder()
                .postBody(textContent.getPostBody())
                .caption(textContent.getCaption())
                .hashtags(textContent.getHashtags())
                .visualConcept(visualConcept.getConceptDescription())
                .reasoning(reasoning)
                .build();
    }
}


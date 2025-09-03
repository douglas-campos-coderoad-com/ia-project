package com.rag.gemini_rag.service.impl;

import com.rag.gemini_rag.dto.AnalyzedPromptContext;
import com.rag.gemini_rag.dto.ContentBriefResponse;
import com.rag.gemini_rag.dto.TextualContent;
import com.rag.gemini_rag.dto.VisualConcept;
import com.rag.gemini_rag.service.IBriefAssemblerService;
import com.rag.gemini_rag.service.IContentGenerationService;
import com.rag.gemini_rag.service.IMarketingOrchestratorService;
import com.rag.gemini_rag.service.IPromptAnalysisService;
import com.rag.gemini_rag.service.IVisualConceptService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@RequiredArgsConstructor
@Service
public class MarketingOrchestratorServiceImpl implements IMarketingOrchestratorService {
    private final IPromptAnalysisService promptAnalysisService;
    private final IContentGenerationService contentGenerationService;
    private final IVisualConceptService visualConceptService;
    private final IBriefAssemblerService briefAssemblerService;
    private final Executor executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

    @Override
    public ContentBriefResponse generateBrief(String rawPrompt) {
        // PASO 1: Analizar el prompt. Este paso debe ser secuencial porque los demás dependen de él.
        AnalyzedPromptContext context = promptAnalysisService.analyze(rawPrompt);
        // PASO 2 y 3: Ejecutar la generación de contenido y visual en PARALELO.
        // Le decimos a CompletableFuture que ejecute cada tarea usando nuestro pool de hilos "taskExecutor".
        CompletableFuture<TextualContent> textContentFuture = CompletableFuture.supplyAsync(
                () -> contentGenerationService.generate(context), executor
        );

        CompletableFuture<VisualConcept> visualConceptFuture = CompletableFuture.supplyAsync(
                () -> visualConceptService.generate(context), executor
        );

        // Esperamos a que AMBAS tareas asíncronas terminen antes de continuar.
        CompletableFuture.allOf(textContentFuture, visualConceptFuture).join();

        try {
            // Obtenemos los resultados de las tareas ya completadas.
            TextualContent textContent = textContentFuture.get();
            VisualConcept visualConcept = visualConceptFuture.get();

            // PASO 4: Ensamblar el brief final una vez que todo está listo.
            return briefAssemblerService.assemble(context, textContent, visualConcept);

        } catch (Exception e) {
            // Manejar excepciones de las tareas asíncronas (buena práctica)
            Thread.currentThread().interrupt();
            throw new RuntimeException("Error durante la generación paralela de contenido", e);
        }
    }
}

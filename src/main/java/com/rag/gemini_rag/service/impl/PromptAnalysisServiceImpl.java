package com.rag.gemini_rag.service.impl;

import com.rag.gemini_rag.dto.AnalysisResponse;
import com.rag.gemini_rag.dto.AnalyzedPromptContext;
import com.rag.gemini_rag.enums.PostType;
import com.rag.gemini_rag.service.IPromptAnalysisService;
import com.rag.gemini_rag.utils.AiJsonParser;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class PromptAnalysisServiceImpl implements IPromptAnalysisService {

     private final ChatClient chatClient;

    public PromptAnalysisServiceImpl(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public AnalyzedPromptContext analyze(String rawPrompt) {
        String postTypes = String.join(", ", Stream.of(PostType.values()).map(Enum::name).toArray(String[]::new));

        // 1. Definimos el formato JSON que esperamos de la IA.
        String jsonFormat = """
            {
              "postType": "ONE_OF_THE_POST_TYPES",
              "tone": "A description of the brand tone",
              "keyFacts": ["list", "of", "key", "facts"],
              "justification": "The reason for my strategic choices."
            }
        """;

        String systemMessageText = """
            You are an expert marketing strategist. Your task is to analyze a user's prompt and extract key strategic information.
            You must classify the prompt into one of the following post types: [%s].
            You must also identify the brand's tone and extract all key factual data points mentioned in the prompt.
            Provide a justification for your choices.
            Respond ONLY with a valid JSON object that conforms to the following format:
            %s
        """.formatted(postTypes, jsonFormat);

        UserMessage userMessage = new UserMessage("Analyze the following marketing prompt:\n\n---\n" + rawPrompt + "\n---");

        Prompt prompt = new Prompt(List.of(new SystemMessage(systemMessageText), userMessage));

        // 2. Obtenemos la respuesta de la IA como un String.
        String jsonResponse = chatClient.prompt(prompt)
                .call()
                .content();

        // 3. Usamos nuestro parser personalizado para convertir el String a un objeto.
        AnalysisResponse response = AiJsonParser.parse(jsonResponse, AnalysisResponse.class);

        if (response == null) {
            // Manejar el error, quizás reintentar o devolver un valor por defecto.
            throw new RuntimeException("No se pudo parsear la respuesta de la IA para el análisis del prompt.");
        }

        return AnalyzedPromptContext.builder()
                .identifiedPostType(response.postType())
                .identifiedTone(response.tone())
                .keyFacts(response.keyFacts())
                .analysisJustification(response.justification())
                .build();
    }
}

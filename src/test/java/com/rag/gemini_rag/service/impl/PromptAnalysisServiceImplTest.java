package com.rag.gemini_rag.service.impl;

import com.rag.gemini_rag.dto.AnalysisResponse;
import com.rag.gemini_rag.dto.AnalyzedPromptContext;
import com.rag.gemini_rag.enums.PostType;
import com.rag.gemini_rag.utils.AiJsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

public class PromptAnalysisServiceImplTest {

    @Mock
    private ChatClient.Builder chatClientBuilder;

    private MockedStatic<AiJsonParser> aiJsonParserMockedStatic;

    @InjectMocks
    private PromptAnalysisServiceImpl promptAnalysisService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        ChatClient chatClient = Mockito.mock(ChatClient.class, Mockito.RETURNS_DEEP_STUBS);
        when(chatClientBuilder.build()).thenReturn(chatClient);
        promptAnalysisService = new PromptAnalysisServiceImpl(chatClientBuilder);
        aiJsonParserMockedStatic = Mockito.mockStatic(AiJsonParser.class);
    }

    @AfterEach
    public void tearDown() {
        aiJsonParserMockedStatic.close();
    }

    @Test
    public void testAnalyze() {
        String rawPrompt = "test prompt";
        List<String> trends = List.of("trend1");
        List<String> insights = List.of("insight1");
        String jsonResponse = "{\"postType\": \"BRAND_AWARENESS\", \"tone\": \"friendly\", \"keyFacts\": [\"fact1\"], \"justification\": \"justification\"}";
        AnalysisResponse analysisResponse = new AnalysisResponse(PostType.BRAND_AWARENESS, "friendly", List.of("fact1"), "justification");

        when(chatClientBuilder.build().prompt(any(Prompt.class)).call().content()).thenReturn(jsonResponse);
        aiJsonParserMockedStatic.when(() -> AiJsonParser.parse(jsonResponse, AnalysisResponse.class)).thenReturn(analysisResponse);

        AnalyzedPromptContext result = promptAnalysisService.analyze(rawPrompt, trends, insights);

        assertNotNull(result);
        assertEquals(PostType.BRAND_AWARENESS, result.identifiedPostType());
        assertEquals("friendly", result.identifiedTone());
        assertEquals(List.of("fact1"), result.keyFacts());
        assertEquals("justification", result.analysisJustification());
        assertEquals(trends, result.realTimeTrends());
        assertEquals(insights, result.performanceInsights());
    }

    @Test
    public void testAnalyzeWithNullResponse() {
        String rawPrompt = "test prompt";
        List<String> trends = List.of("trend1");
        List<String> insights = List.of("insight1");
        String jsonResponse = "invalid json";

        when(chatClientBuilder.build().prompt(any(Prompt.class)).call().content()).thenReturn(jsonResponse);
        aiJsonParserMockedStatic.when(() -> AiJsonParser.parse(jsonResponse, AnalysisResponse.class)).thenReturn(null);

        assertThrows(RuntimeException.class, () -> {
            promptAnalysisService.analyze(rawPrompt, trends, insights);
        });
    }
}

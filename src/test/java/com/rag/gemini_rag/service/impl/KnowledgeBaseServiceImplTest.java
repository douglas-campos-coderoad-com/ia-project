package com.rag.gemini_rag.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class KnowledgeBaseServiceImplTest {

    @Mock
    private VectorStore vectorStore;

    @InjectMocks
    private KnowledgeBaseServiceImpl knowledgeBaseService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testInitialize() {
        knowledgeBaseService.initialize();
        ArgumentCaptor<List<Document>> captor = ArgumentCaptor.forClass(List.class);
        verify(vectorStore, times(1)).add(captor.capture());

        List<Document> documents = captor.getValue();
        assertEquals(6, documents.size());
        assertEquals("insight-1", documents.get(0).getId());
    }

    @Test
    public void testFindRelevantInsights() {
        String topic = "test topic";
        int limit = 5;
        List<Document> mockDocuments = List.of(new Document("doc1", "content1", Map.of()), new Document("doc2", "content2", Map.of()));
        when(vectorStore.similaritySearch(any(SearchRequest.class))).thenReturn(mockDocuments);

        List<String> insights = knowledgeBaseService.findRelevantInsights(topic, limit);

        ArgumentCaptor<SearchRequest> captor = ArgumentCaptor.forClass(SearchRequest.class);
        verify(vectorStore, times(1)).similaritySearch(captor.capture());

        SearchRequest capturedRequest = captor.getValue();
        assertEquals(topic, capturedRequest.getQuery());
        assertEquals(limit, capturedRequest.getTopK());

        List<String> expectedInsights = mockDocuments.stream().map(Document::getText).collect(Collectors.toList());
        assertEquals(expectedInsights, insights);
    }
}

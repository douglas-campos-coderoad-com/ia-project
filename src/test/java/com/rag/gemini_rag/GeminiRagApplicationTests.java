package com.rag.gemini_rag;

import com.rag.gemini_rag.service.IRealTimeContextService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.embedding.EmbeddingModel;

@SpringBootTest
class GeminiRagApplicationTests {

	@MockBean
	private VectorStore vectorStore;

	@MockBean
	private ChatModel chatModel;

	@MockBean
	private EmbeddingModel embeddingModel;

	@MockBean
	private IRealTimeContextService realTimeContextService;

	@Test
	void contextLoads() {
	}

}

package com.rag.gemini_rag.service;

import com.rag.gemini_rag.dto.AnalyzedPromptContext;

public interface IPromptAnalysisService {
    AnalyzedPromptContext analyze(String rawPrompt);
}

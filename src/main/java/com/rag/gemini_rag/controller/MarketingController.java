package com.rag.gemini_rag.controller;

import com.rag.gemini_rag.dto.ContentBriefResponse;
import com.rag.gemini_rag.dto.PromptRequest;
import com.rag.gemini_rag.service.IMarketingOrchestratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/marketing")
public class MarketingController {
    private final IMarketingOrchestratorService marketingOrchestrator;

    public MarketingController(IMarketingOrchestratorService marketingOrchestrator) {
        this.marketingOrchestrator = marketingOrchestrator;
    }

    @PostMapping("/generate-brief")
    public ResponseEntity<ContentBriefResponse> generateContentBrief(@RequestBody PromptRequest request) {
        ContentBriefResponse response = marketingOrchestrator.generateBrief(request.prompt());
        return ResponseEntity.ok(response);
    }
}

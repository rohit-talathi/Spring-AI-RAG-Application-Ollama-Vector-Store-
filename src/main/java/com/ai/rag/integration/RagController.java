package com.ai.rag.integration;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/ask")
    public Answer ask(@RequestBody Question question){
        return ragService.askQuestion(question);
    }

    @GetMapping("/health")
    public String health() {
        return "RAG service is running!";
    }

}

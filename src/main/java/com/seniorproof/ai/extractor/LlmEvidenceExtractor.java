package com.seniorproof.ai.extractor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.seniorproof.ai.dto.EvidenceExtraction;
import com.seniorproof.ai.prompt.ExtractorPromptFactory;
import com.seniorproof.assessment.model.ScenarioDefinition;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.stereotype.Service;

@Service
public class LlmEvidenceExtractor implements EvidenceExtractor {
    private final ChatLanguageModel model;
    private final ExtractorPromptFactory promptFactory;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public LlmEvidenceExtractor(ChatLanguageModel model, ExtractorPromptFactory promptFactory) {
        this.model = model;
        this.promptFactory = promptFactory;
    }

    @Override
    public EvidenceExtraction extract(ScenarioDefinition scenarioDefinition, String answer) {
        String prompt = promptFactory.buildPrompt(scenarioDefinition, answer);
        String raw = model.generate(prompt);
        try {
            return objectMapper.readValue(raw, EvidenceExtraction.class);
        } catch (Exception e) {
            throw new IllegalStateException("Extractor returned invalid JSON: " + raw, e);
        }
    }
}

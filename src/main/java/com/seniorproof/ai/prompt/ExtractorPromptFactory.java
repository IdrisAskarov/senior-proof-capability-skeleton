package com.seniorproof.ai.prompt;

import com.seniorproof.assessment.model.ScenarioDefinition;
import org.springframework.stereotype.Component;

@Component
public class ExtractorPromptFactory {
    private final PromptLoader promptLoader;

    public ExtractorPromptFactory(PromptLoader promptLoader) {
        this.promptLoader = promptLoader;
    }

    public String buildPrompt(ScenarioDefinition scenarioDefinition, String answer) {
        String template = promptLoader.loadPrompt(scenarioDefinition.getPromptPath());
        return template.replace("{{answer}}", answer == null ? "" : answer);
    }
}

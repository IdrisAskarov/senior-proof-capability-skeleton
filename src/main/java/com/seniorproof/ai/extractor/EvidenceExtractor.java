package com.seniorproof.ai.extractor;

import com.seniorproof.ai.dto.EvidenceExtraction;
import com.seniorproof.assessment.model.ScenarioDefinition;

public interface EvidenceExtractor {
    EvidenceExtraction extract(ScenarioDefinition scenarioDefinition, String answer);
}

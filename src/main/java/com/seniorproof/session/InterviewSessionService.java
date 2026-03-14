package com.seniorproof.session;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.seniorproof.ai.dto.EvidenceExtraction;
import com.seniorproof.ai.extractor.EvidenceExtractor;
import com.seniorproof.ai.verifier.ExtractionVerifier;
import com.seniorproof.assessment.capability.CapabilityVector;
import com.seniorproof.assessment.model.EngineerLevel;
import com.seniorproof.assessment.model.ScenarioDefinition;
import com.seniorproof.assessment.model.ScenarioId;
import com.seniorproof.assessment.rules.ScenarioRuleRegistry;
import com.seniorproof.assessment.scoring.CapabilityScorer;
import com.seniorproof.assessment.scoring.LevelDeriver;
import com.seniorproof.persistence.entity.EvaluationRunEntity;
import com.seniorproof.persistence.entity.ScenarioResultEntity;
import com.seniorproof.persistence.repository.EvaluationRunRepository;
import com.seniorproof.persistence.repository.ScenarioResultRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class InterviewSessionService {
    private final ScenarioCatalog scenarioCatalog;
    private final EvidenceExtractor evidenceExtractor;
    private final ExtractionVerifier extractionVerifier;
    private final ScenarioRuleRegistry ruleRegistry;
    private final CapabilityScorer capabilityScorer;
    private final LevelDeriver levelDeriver;
    private final EvaluationRunRepository evaluationRunRepository;
    private final ScenarioResultRepository scenarioResultRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public InterviewSessionService(
            ScenarioCatalog scenarioCatalog,
            EvidenceExtractor evidenceExtractor,
            ExtractionVerifier extractionVerifier,
            ScenarioRuleRegistry ruleRegistry,
            CapabilityScorer capabilityScorer,
            LevelDeriver levelDeriver,
            EvaluationRunRepository evaluationRunRepository,
            ScenarioResultRepository scenarioResultRepository
    ) {
        this.scenarioCatalog = scenarioCatalog;
        this.evidenceExtractor = evidenceExtractor;
        this.extractionVerifier = extractionVerifier;
        this.ruleRegistry = ruleRegistry;
        this.capabilityScorer = capabilityScorer;
        this.levelDeriver = levelDeriver;
        this.evaluationRunRepository = evaluationRunRepository;
        this.scenarioResultRepository = scenarioResultRepository;
    }

    @Transactional
    public ScenarioResultEntity evaluateAnswer(UUID sessionId, ScenarioId scenarioId, String answer) {
        ScenarioDefinition scenarioDefinition = scenarioCatalog.get(scenarioId);
        EvidenceExtraction extraction = evidenceExtractor.extract(scenarioDefinition, answer);
        extractionVerifier.verifyExactQuotes(answer, extraction);

        CapabilityVector vector = capabilityScorer.score(extraction, ruleRegistry.get(scenarioId));
        EngineerLevel level = levelDeriver.derive(vector);

        EvaluationRunEntity run = new EvaluationRunEntity();
        run.setId(UUID.randomUUID());
        run.setSessionId(sessionId);
        run.setScenarioId(scenarioId.name());
        run.setPromptVersion("hashmap-v1");
        run.setModelName("configured-openai-model");
        run.setExtractionJson(writeJson(extraction));
        run.setCapabilityVectorJson(writeJson(vector.getScores()));
        run.setCreatedAt(Instant.now());
        evaluationRunRepository.save(run);

        ScenarioResultEntity result = new ScenarioResultEntity();
        result.setId(UUID.randomUUID());
        result.setSessionId(sessionId);
        result.setScenarioId(scenarioId.name());
        result.setCapabilityVectorJson(writeJson(vector.getScores()));
        result.setDerivedLevel(level.name());
        result.setCreatedAt(Instant.now());
        return scenarioResultRepository.save(result);
    }

    private String writeJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize JSON", e);
        }
    }
}

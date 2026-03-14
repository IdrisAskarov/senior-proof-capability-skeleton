package com.seniorproof.session;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.seniorproof.assessment.capability.Capability;
import com.seniorproof.assessment.capability.CapabilityVector;
import com.seniorproof.assessment.model.EngineerLevel;
import com.seniorproof.assessment.scoring.LevelDeriver;
import com.seniorproof.assessment.scoring.SessionCapabilityAggregator;
import com.seniorproof.persistence.entity.ScenarioResultEntity;
import com.seniorproof.persistence.entity.SessionProfileEntity;
import com.seniorproof.persistence.repository.ScenarioResultRepository;
import com.seniorproof.persistence.repository.SessionProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class SessionSummaryService {
    private final ScenarioResultRepository scenarioResultRepository;
    private final SessionProfileRepository sessionProfileRepository;
    private final SessionCapabilityAggregator aggregator;
    private final LevelDeriver levelDeriver;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SessionSummaryService(
            ScenarioResultRepository scenarioResultRepository,
            SessionProfileRepository sessionProfileRepository,
            SessionCapabilityAggregator aggregator,
            LevelDeriver levelDeriver
    ) {
        this.scenarioResultRepository = scenarioResultRepository;
        this.sessionProfileRepository = sessionProfileRepository;
        this.aggregator = aggregator;
        this.levelDeriver = levelDeriver;
    }

    @Transactional
    public SessionProfileEntity summarize(UUID sessionId) {
        List<ScenarioResultEntity> results = scenarioResultRepository.findBySessionId(sessionId);
        List<CapabilityVector> vectors = new ArrayList<>();
        for (ScenarioResultEntity result : results) {
            vectors.add(readCapabilityVector(result.getCapabilityVectorJson()));
        }

        CapabilityVector aggregated = aggregator.aggregate(vectors);
        EngineerLevel level = levelDeriver.derive(aggregated);

        SessionProfileEntity profile = new SessionProfileEntity();
        profile.setId(UUID.randomUUID());
        profile.setSessionId(sessionId);
        profile.setCapabilityVectorJson(writeCapabilityVector(aggregated));
        profile.setDerivedLevel(level.name());
        profile.setConfidence(results.size() >= 3 ? "HIGH" : "LOW");
        profile.setCreatedAt(Instant.now());
        return sessionProfileRepository.save(profile);
    }

    private CapabilityVector readCapabilityVector(String json) {
        CapabilityVector vector = new CapabilityVector();
        try {
            JsonNode node = objectMapper.readTree(json);
            for (Capability capability : Capability.values()) {
                if (node.has(capability.name())) {
                    vector.add(capability, node.get(capability.name()).asInt());
                }
            }
            return vector;
        } catch (Exception e) {
            throw new IllegalStateException("Cannot parse capability vector json: " + json, e);
        }
    }

    private String writeCapabilityVector(CapabilityVector vector) {
        try {
            return objectMapper.writeValueAsString(vector.getScores());
        } catch (Exception e) {
            throw new IllegalStateException("Cannot write capability vector json", e);
        }
    }
}

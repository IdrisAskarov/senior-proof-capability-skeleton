package com.seniorproof.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "evaluation_runs")
public class EvaluationRunEntity {
    @Id
    private UUID id;
    @Column(nullable = false)
    private UUID sessionId;
    @Column(nullable = false)
    private String scenarioId;
    @Column(nullable = false)
    private String promptVersion;
    @Column(nullable = false)
    private String modelName;
    @Column(length = 50000)
    private String extractionJson;
    @Column(length = 50000)
    private String capabilityVectorJson;
    @Column(nullable = false)
    private Instant createdAt;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getSessionId() { return sessionId; }
    public void setSessionId(UUID sessionId) { this.sessionId = sessionId; }
    public String getScenarioId() { return scenarioId; }
    public void setScenarioId(String scenarioId) { this.scenarioId = scenarioId; }
    public String getPromptVersion() { return promptVersion; }
    public void setPromptVersion(String promptVersion) { this.promptVersion = promptVersion; }
    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }
    public String getExtractionJson() { return extractionJson; }
    public void setExtractionJson(String extractionJson) { this.extractionJson = extractionJson; }
    public String getCapabilityVectorJson() { return capabilityVectorJson; }
    public void setCapabilityVectorJson(String capabilityVectorJson) { this.capabilityVectorJson = capabilityVectorJson; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}

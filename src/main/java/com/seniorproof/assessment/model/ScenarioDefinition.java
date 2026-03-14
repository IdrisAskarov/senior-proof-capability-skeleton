package com.seniorproof.assessment.model;

import com.seniorproof.assessment.capability.Capability;

import java.util.List;

public class ScenarioDefinition {
    private final ScenarioId id;
    private final String title;
    private final String promptPath;
    private final List<Capability> capabilitiesTested;

    public ScenarioDefinition(ScenarioId id, String title, String promptPath, List<Capability> capabilitiesTested) {
        this.id = id;
        this.title = title;
        this.promptPath = promptPath;
        this.capabilitiesTested = capabilitiesTested;
    }

    public ScenarioId getId() { return id; }
    public String getTitle() { return title; }
    public String getPromptPath() { return promptPath; }
    public List<Capability> getCapabilitiesTested() { return capabilitiesTested; }
}

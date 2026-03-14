package com.seniorproof.assessment.rules;

import com.seniorproof.assessment.model.ScenarioId;

import java.util.List;

public class ScenarioRuleSet {
    private final ScenarioId scenarioId;
    private final List<ScoreRule> rules;

    public ScenarioRuleSet(ScenarioId scenarioId, List<ScoreRule> rules) {
        this.scenarioId = scenarioId;
        this.rules = rules;
    }

    public ScenarioId getScenarioId() { return scenarioId; }
    public List<ScoreRule> getRules() { return rules; }
}

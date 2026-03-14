package com.seniorproof.session;

import com.seniorproof.assessment.capability.Capability;
import com.seniorproof.assessment.model.ScenarioDefinition;
import com.seniorproof.assessment.model.ScenarioId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class ScenarioCatalog {
    private final Map<ScenarioId, ScenarioDefinition> scenarios = Map.of(
            ScenarioId.HASHMAP_CONCURRENCY,
            new ScenarioDefinition(
                    ScenarioId.HASHMAP_CONCURRENCY,
                    "HashMap concurrency under load",
                    "prompts/hashmap_extractor_prompt.txt",
                    List.of(
                            Capability.DEBUGGING_REASONING,
                            Capability.CONCURRENCY_UNDERSTANDING,
                            Capability.MECHANISM_EXPLANATION,
                            Capability.FIX_SELECTION,
                            Capability.TRADEOFF_ANALYSIS,
                            Capability.ARCHITECTURE_THINKING,
                            Capability.DISTRIBUTED_SYSTEM_AWARENESS
                    )
            )
    );

    public ScenarioDefinition get(ScenarioId scenarioId) {
        ScenarioDefinition definition = scenarios.get(scenarioId);
        if (definition == null) throw new IllegalArgumentException("Unknown scenario: " + scenarioId);
        return definition;
    }

    public Map<ScenarioId, ScenarioDefinition> all() {
        return scenarios;
    }
}

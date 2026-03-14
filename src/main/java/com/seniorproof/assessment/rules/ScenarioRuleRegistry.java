package com.seniorproof.assessment.rules;

import com.seniorproof.ai.dto.ArchitectureObservation;
import com.seniorproof.ai.dto.ClaimType;
import com.seniorproof.ai.dto.FixType;
import com.seniorproof.assessment.capability.Capability;
import com.seniorproof.assessment.model.ScenarioId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

import static com.seniorproof.assessment.rules.RuleConditions.*;

@Component
public class ScenarioRuleRegistry {
    private final Map<ScenarioId, ScenarioRuleSet> ruleSets;

    public ScenarioRuleRegistry() {
        this.ruleSets = Map.of(ScenarioId.HASHMAP_CONCURRENCY, buildHashMapRuleSet());
    }

    public ScenarioRuleSet get(ScenarioId scenarioId) {
        ScenarioRuleSet ruleSet = ruleSets.get(scenarioId);
        if (ruleSet == null) throw new IllegalArgumentException("No rule set registered for scenario: " + scenarioId);
        return ruleSet;
    }

    private ScenarioRuleSet buildHashMapRuleSet() {
        return new ScenarioRuleSet(
                ScenarioId.HASHMAP_CONCURRENCY,
                List.of(
                        new ScoreRule(or(claim(ClaimType.HASHMAP_NOT_THREAD_SAFE), claim(ClaimType.HASHMAP_USED_CONCURRENTLY)), Capability.CONCURRENCY_UNDERSTANDING, 2),
                        new ScoreRule(and(claim(ClaimType.STRUCTURAL_CORRUPTION), mechanism()), Capability.DEBUGGING_REASONING, 3),
                        new ScoreRule(claim(ClaimType.RESIZE_REHASH_PROBLEM), Capability.MECHANISM_EXPLANATION, 3),
                        new ScoreRule(and(fix(FixType.CONCURRENT_MAP), reasoning()), Capability.FIX_SELECTION, 2),
                        new ScoreRule(tradeoffText(), Capability.TRADEOFF_ANALYSIS, 2),
                        new ScoreRule(and(and(claim(ClaimType.SESSION_STATE_ARCHITECTURE_PROBLEM), claim(ClaimType.DISTRIBUTED_SESSION_SOLUTION)), reasoning()), Capability.ARCHITECTURE_THINKING, 3),
                        new ScoreRule(and(architectureObservation(ArchitectureObservation.DISTRIBUTED_STATE_SOLUTION), reasoning()), Capability.DISTRIBUTED_SYSTEM_AWARENESS, 3)
                )
        );
    }
}

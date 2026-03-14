package com.seniorproof.assessment.rules;

import com.seniorproof.ai.dto.ArchitectureObservation;
import com.seniorproof.ai.dto.ClaimEvidence;
import com.seniorproof.ai.dto.ClaimType;
import com.seniorproof.ai.dto.FixType;

public final class RuleConditions {
    private RuleConditions() {}

    public static RuleCondition claim(ClaimType type) {
        return e -> e.getClaims() != null && e.getClaims().stream().map(ClaimEvidence::getClaimType).anyMatch(type::equals);
    }

    public static RuleCondition reasoning() {
        return e -> e.getDiagnosticReasoning() != null && !e.getDiagnosticReasoning().isEmpty();
    }

    public static RuleCondition mechanism() {
        return e -> e.getMechanismEvidence() != null && !e.getMechanismEvidence().isEmpty();
    }

    public static RuleCondition tradeoffText() {
        return e -> e.getTradeoffs() != null && !e.getTradeoffs().isEmpty();
    }

    public static RuleCondition architectureObservation(ArchitectureObservation observation) {
        return e -> e.getArchitectureObservations() != null && e.getArchitectureObservations().contains(observation);
    }

    public static RuleCondition fix(FixType fixType) {
        return e -> e.getFixes() != null && e.getFixes().stream().anyMatch(f -> f.getFixType() == fixType);
    }

    public static RuleCondition and(RuleCondition left, RuleCondition right) {
        return e -> left.matches(e) && right.matches(e);
    }

    public static RuleCondition or(RuleCondition left, RuleCondition right) {
        return e -> left.matches(e) || right.matches(e);
    }
}

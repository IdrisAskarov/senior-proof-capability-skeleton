package com.seniorproof.assessment.rules;

import com.seniorproof.ai.dto.EvidenceExtraction;

@FunctionalInterface
public interface RuleCondition {
    boolean matches(EvidenceExtraction extraction);
}

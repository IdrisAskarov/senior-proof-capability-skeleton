package com.seniorproof.assessment.scoring;

import com.seniorproof.ai.dto.EvidenceExtraction;
import com.seniorproof.assessment.capability.CapabilityVector;
import com.seniorproof.assessment.rules.ScoreRule;
import com.seniorproof.assessment.rules.ScenarioRuleSet;
import org.springframework.stereotype.Service;

@Service
public class CapabilityScorer {
    public CapabilityVector score(EvidenceExtraction extraction, ScenarioRuleSet ruleSet) {
        CapabilityVector vector = new CapabilityVector();
        for (ScoreRule rule : ruleSet.getRules()) {
            if (rule.condition().matches(extraction)) {
                vector.add(rule.capability(), rule.score());
            }
        }
        if (looksLikeKeywordDump(extraction)) {
            vector.addPenalty(3);
        }
        return vector;
    }

    private boolean looksLikeKeywordDump(EvidenceExtraction extraction) {
        boolean noReasoning = extraction.getDiagnosticReasoning() == null || extraction.getDiagnosticReasoning().isEmpty();
        boolean noMechanism = extraction.getMechanismEvidence() == null || extraction.getMechanismEvidence().isEmpty();
        int claimCount = extraction.getClaims() == null ? 0 : extraction.getClaims().size();
        int fixCount = extraction.getFixes() == null ? 0 : extraction.getFixes().size();
        return noReasoning && noMechanism && (claimCount + fixCount) > 1;
    }
}

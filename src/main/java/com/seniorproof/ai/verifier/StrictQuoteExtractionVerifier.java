package com.seniorproof.ai.verifier;

import com.seniorproof.ai.dto.EvidenceExtraction;
import org.springframework.stereotype.Component;

@Component
public class StrictQuoteExtractionVerifier implements ExtractionVerifier {
    @Override
    public void verifyExactQuotes(String answer, EvidenceExtraction extraction) {
        if (answer == null || extraction == null) return;
        if (extraction.getClaims() != null) {
            extraction.getClaims().removeIf(c -> !matches(answer, c.getQuote(), c.getStartOffset(), c.getEndOffset()));
        }
        if (extraction.getFixes() != null) {
            extraction.getFixes().removeIf(f -> !matches(answer, f.getQuote(), f.getStartOffset(), f.getEndOffset()));
        }
    }

    private boolean matches(String answer, String quote, int start, int end) {
        if (quote == null || start < 0 || end > answer.length() || start >= end) return false;
        return answer.substring(start, end).equals(quote);
    }
}

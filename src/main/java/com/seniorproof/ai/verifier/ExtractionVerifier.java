package com.seniorproof.ai.verifier;

import com.seniorproof.ai.dto.EvidenceExtraction;

public interface ExtractionVerifier {
    void verifyExactQuotes(String answer, EvidenceExtraction extraction);
}

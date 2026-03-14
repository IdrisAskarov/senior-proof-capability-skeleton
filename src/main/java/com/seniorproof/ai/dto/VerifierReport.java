package com.seniorproof.ai.dto;

import java.util.List;

public class VerifierReport {
    private List<ClaimType> unsupportedClaims;
    private List<String> missingEvidenceBuckets;
    private String uncertaintyReason;

    public List<ClaimType> getUnsupportedClaims() { return unsupportedClaims; }
    public void setUnsupportedClaims(List<ClaimType> unsupportedClaims) { this.unsupportedClaims = unsupportedClaims; }
    public List<String> getMissingEvidenceBuckets() { return missingEvidenceBuckets; }
    public void setMissingEvidenceBuckets(List<String> missingEvidenceBuckets) { this.missingEvidenceBuckets = missingEvidenceBuckets; }
    public String getUncertaintyReason() { return uncertaintyReason; }
    public void setUncertaintyReason(String uncertaintyReason) { this.uncertaintyReason = uncertaintyReason; }
}

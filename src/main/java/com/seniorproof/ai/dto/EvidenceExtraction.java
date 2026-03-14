package com.seniorproof.ai.dto;

import java.util.List;

public class EvidenceExtraction {
    private List<ClaimEvidence> claims;
    private List<FixEvidence> fixes;
    private List<String> tradeoffs;
    private List<String> diagnosticReasoning;
    private List<String> mechanismEvidence;
    private List<ArchitectureObservation> architectureObservations;
    private List<String> unsupportedClaims;
    private List<String> missingAreas;

    public List<ClaimEvidence> getClaims() { return claims; }
    public void setClaims(List<ClaimEvidence> claims) { this.claims = claims; }
    public List<FixEvidence> getFixes() { return fixes; }
    public void setFixes(List<FixEvidence> fixes) { this.fixes = fixes; }
    public List<String> getTradeoffs() { return tradeoffs; }
    public void setTradeoffs(List<String> tradeoffs) { this.tradeoffs = tradeoffs; }
    public List<String> getDiagnosticReasoning() { return diagnosticReasoning; }
    public void setDiagnosticReasoning(List<String> diagnosticReasoning) { this.diagnosticReasoning = diagnosticReasoning; }
    public List<String> getMechanismEvidence() { return mechanismEvidence; }
    public void setMechanismEvidence(List<String> mechanismEvidence) { this.mechanismEvidence = mechanismEvidence; }
    public List<ArchitectureObservation> getArchitectureObservations() { return architectureObservations; }
    public void setArchitectureObservations(List<ArchitectureObservation> architectureObservations) { this.architectureObservations = architectureObservations; }
    public List<String> getUnsupportedClaims() { return unsupportedClaims; }
    public void setUnsupportedClaims(List<String> unsupportedClaims) { this.unsupportedClaims = unsupportedClaims; }
    public List<String> getMissingAreas() { return missingAreas; }
    public void setMissingAreas(List<String> missingAreas) { this.missingAreas = missingAreas; }
}

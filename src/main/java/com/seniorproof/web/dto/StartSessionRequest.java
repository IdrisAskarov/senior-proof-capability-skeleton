package com.seniorproof.web.dto;

import jakarta.validation.constraints.NotBlank;

public class StartSessionRequest {
    @NotBlank
    private String candidateName;

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
}

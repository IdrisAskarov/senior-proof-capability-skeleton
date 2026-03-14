package com.seniorproof.web.dto;

import java.util.UUID;

public record SessionSummaryResponse(UUID sessionId, String derivedLevel, String confidence, String capabilityVectorJson) {}

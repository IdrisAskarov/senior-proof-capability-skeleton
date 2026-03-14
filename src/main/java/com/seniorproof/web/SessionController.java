package com.seniorproof.web;

import com.seniorproof.assessment.model.ScenarioId;
import com.seniorproof.persistence.entity.ScenarioResultEntity;
import com.seniorproof.persistence.entity.SessionProfileEntity;
import com.seniorproof.persistence.repository.SessionProfileRepository;
import com.seniorproof.session.InterviewSessionService;
import com.seniorproof.session.SessionSummaryService;
import com.seniorproof.web.dto.SessionSummaryResponse;
import com.seniorproof.web.dto.StartSessionRequest;
import com.seniorproof.web.dto.StartSessionResponse;
import com.seniorproof.web.dto.SubmitAnswerRequest;
import com.seniorproof.web.dto.SubmitAnswerResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {
    private final InterviewSessionService interviewSessionService;
    private final SessionSummaryService sessionSummaryService;
    private final SessionProfileRepository sessionProfileRepository;

    public SessionController(InterviewSessionService interviewSessionService,
                             SessionSummaryService sessionSummaryService,
                             SessionProfileRepository sessionProfileRepository) {
        this.interviewSessionService = interviewSessionService;
        this.sessionSummaryService = sessionSummaryService;
        this.sessionProfileRepository = sessionProfileRepository;
    }

    @PostMapping
    public StartSessionResponse start(@Valid @RequestBody StartSessionRequest request) {
        return new StartSessionResponse(UUID.randomUUID());
    }

    @PostMapping("/{sessionId}/answers")
    public SubmitAnswerResponse submitAnswer(@PathVariable UUID sessionId, @Valid @RequestBody SubmitAnswerRequest request) {
        ScenarioResultEntity result = interviewSessionService.evaluateAnswer(
                sessionId,
                ScenarioId.valueOf(request.getScenarioId()),
                request.getAnswer()
        );
        return new SubmitAnswerResponse(result.getScenarioId(), result.getDerivedLevel(), result.getCapabilityVectorJson());
    }

    @PostMapping("/{sessionId}/summary")
    public SessionSummaryResponse summarize(@PathVariable UUID sessionId) {
        SessionProfileEntity profile = sessionSummaryService.summarize(sessionId);
        return new SessionSummaryResponse(sessionId, profile.getDerivedLevel(), profile.getConfidence(), profile.getCapabilityVectorJson());
    }

    @GetMapping("/{sessionId}/summary")
    public SessionSummaryResponse getSummary(@PathVariable UUID sessionId) {
        SessionProfileEntity profile = sessionProfileRepository.findTopBySessionIdOrderByCreatedAtDesc(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("No session summary found for " + sessionId));
        return new SessionSummaryResponse(sessionId, profile.getDerivedLevel(), profile.getConfidence(), profile.getCapabilityVectorJson());
    }
}

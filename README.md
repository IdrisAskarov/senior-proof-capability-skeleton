# Senior Proof Capability Skeleton

Capability-based AI assessment skeleton.

Core philosophy:

```text
AI extracts evidence
Rules convert evidence -> capabilities
Capabilities aggregate -> engineer profile
Profile -> level
```

## Run

```bash
docker compose up -d
export OPENAI_API_KEY="your_key"
gradle bootRun
```

Endpoints:
- GET /api/scenarios
- POST /api/sessions
- POST /api/sessions/{sessionId}/answers
- POST /api/sessions/{sessionId}/summary

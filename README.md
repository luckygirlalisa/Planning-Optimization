# Workforce Planning (Timefold Solver)

Assign **jobs** to **staff** with the right skills. The solver searches for the highest-scoring plan within a configurable time limit (default **1 minute**).

## Scoring rules

| Type | Rule | Points |
|------|------|--------|
| Hard | Assigned staff lacks the job's required skill | **-10,000** hard per violation |
| Soft | Critical job assigned to a high performer | **+1** soft per match |

## Stack

- Java 17+
- [Timefold Solver](https://timefold.ai) 1.24.0
- Spring Boot 3.4 (REST API)
- Gradle 8+ (wrapper included)

## Run the API

```bash
cd workforce-planning
./gradlew bootRun
```

The server starts on **http://localhost:8080**.

### Get the optimized plan

```bash
curl -s http://localhost:8080/api/plan | jq
```

This runs the solver on demo data and returns JSON. The request may take up to **1 minute** (see `workforce.planning.solving-duration-minutes` in `application.yml`).

### Example response (abbreviated)

```json
{
  "score": {
    "hardScore": 0,
    "softScore": 5,
    "display": "0hard/5soft"
  },
  "assignments": [
    {
      "jobId": "J1",
      "jobTitle": "Payment gateway hotfix",
      "requiredSkill": "JAVA",
      "critical": true,
      "assignedStaffName": "Alice",
      "skillMatch": true
    }
  ],
  "summary": {
    "highPerformerOnCriticalJobMatches": 3,
    "skillMismatchCount": 0
  }
}
```

## Project layout (DDD)

```
src/main/java/com/example/workforce/
  domain/model/              Skill, Staff, Job
  domain/planning/           WorkforceSchedule
  domain/policy/             ScoringPolicy
  application/               PlanningService, DemoDataFactory
  application/api/           PlanMapper, DTOs
  infrastructure/solver/     WorkforceConstraintProvider
  infrastructure/web/      PlanningController
  infrastructure/config/   SolverConfiguration
```

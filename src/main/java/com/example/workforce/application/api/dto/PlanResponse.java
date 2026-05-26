package com.example.workforce.application.api.dto;

import java.util.List;

/**
 * API representation of an optimized workforce plan.
 */
public record PlanResponse(
    ScoreResponse score,
    List<JobAssignmentResponse> assignments,
    ConstraintSummaryResponse summary) {}

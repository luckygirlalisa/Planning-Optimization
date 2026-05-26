package com.example.workforce.application.api.dto;

public record ConstraintSummaryResponse(
    int highPerformerOnCriticalJobMatches,
    int skillMismatchCount,
    int highPerformerRewardPerMatch,
    int skillMismatchPenaltyPerViolation) {}

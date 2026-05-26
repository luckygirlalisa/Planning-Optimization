package com.example.workforce.domain.policy;

/**
 * Scoring policy constants (aligned with constraint definitions).
 */
public final class ScoringPolicy {

  public static final int SKILL_MISMATCH_PENALTY = 10_000;
  public static final int HIGH_PERFORMER_ON_CRITICAL_REWARD = 1;

  private ScoringPolicy() {}
}

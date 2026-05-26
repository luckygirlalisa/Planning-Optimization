package com.example.workforce.infrastructure.solver;

import com.example.workforce.domain.model.Job;
import com.example.workforce.domain.policy.ScoringPolicy;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import ai.timefold.solver.core.api.score.stream.Constraint;
import ai.timefold.solver.core.api.score.stream.ConstraintFactory;
import ai.timefold.solver.core.api.score.stream.ConstraintProvider;

/**
 * Workforce planning constraints: skill match (hard) and high performers on critical jobs (soft).
 */
public class WorkforceConstraintProvider implements ConstraintProvider {

  @Override
  public Constraint[] defineConstraints(ConstraintFactory constraintFactory) {
    return new Constraint[] {
      requiredSkillMustMatch(constraintFactory),
      highPerformerOnCriticalJob(constraintFactory)
    };
  }

  /** Hard: assigned staff must have the job's required skill; otherwise penalize 10,000 per violation. */
  Constraint requiredSkillMustMatch(ConstraintFactory constraintFactory) {
    return constraintFactory
        .forEach(Job.class)
        .filter(job -> job.getAssignedStaff() != null)
        .filter(job -> !job.getAssignedStaff().hasSkill(job.getRequiredSkill()))
        .penalize(HardSoftScore.ofHard(ScoringPolicy.SKILL_MISMATCH_PENALTY))
        .asConstraint("Required skill not met");
  }

  /** Soft: critical jobs assigned to high performers reward 1 point per match. */
  Constraint highPerformerOnCriticalJob(ConstraintFactory constraintFactory) {
    return constraintFactory
        .forEach(Job.class)
        .filter(job -> job.getAssignedStaff() != null)
        .filter(Job::isCritical)
        .filter(job -> job.getAssignedStaff().isHighPerformer())
        .reward(HardSoftScore.ofSoft(ScoringPolicy.HIGH_PERFORMER_ON_CRITICAL_REWARD))
        .asConstraint("High performer on critical job");
  }
}

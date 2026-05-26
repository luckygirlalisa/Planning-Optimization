package com.example.workforce.application.api;

import java.util.List;

import com.example.workforce.application.api.dto.ConstraintSummaryResponse;
import com.example.workforce.application.api.dto.JobAssignmentResponse;
import com.example.workforce.application.api.dto.PlanResponse;
import com.example.workforce.application.api.dto.ScoreResponse;
import com.example.workforce.domain.model.Job;
import com.example.workforce.domain.model.Staff;
import com.example.workforce.domain.planning.WorkforceSchedule;
import com.example.workforce.domain.policy.ScoringPolicy;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;

public final class PlanMapper {

  private PlanMapper() {}

  public static PlanResponse toResponse(WorkforceSchedule schedule) {
    HardSoftScore score = schedule.getScore();
    return new PlanResponse(
        toScoreResponse(score),
        schedule.getJobList().stream().map(PlanMapper::toAssignment).toList(),
        toSummary(schedule));
  }

  private static ScoreResponse toScoreResponse(HardSoftScore score) {
    if (score == null) {
      return new ScoreResponse(0, 0, "uninitialized");
    }
    return new ScoreResponse(score.hardScore(), score.softScore(), score.toString());
  }

  private static JobAssignmentResponse toAssignment(Job job) {
    Staff staff = job.getAssignedStaff();
    boolean skillMatch = staff != null && staff.hasSkill(job.getRequiredSkill());
    return new JobAssignmentResponse(
        job.getId(),
        job.getTitle(),
        job.getRequiredSkill().name(),
        job.isCritical(),
        job.getHoursUntilDeadline(),
        staff == null ? null : staff.getId(),
        staff == null ? null : staff.getName(),
        staff == null ? 0 : staff.getPerformanceLevel(),
        skillMatch);
  }

  private static ConstraintSummaryResponse toSummary(WorkforceSchedule schedule) {
    List<Job> jobs = schedule.getJobList();
    long criticalMatches =
        jobs.stream().filter(Job::isCritical).filter(Job::isAssignedToHighPerformer).count();
    long skillMismatches =
        jobs.stream()
            .filter(job -> job.getAssignedStaff() != null)
            .filter(job -> !job.getAssignedStaff().hasSkill(job.getRequiredSkill()))
            .count();
    return new ConstraintSummaryResponse(
        (int) criticalMatches,
        (int) skillMismatches,
        ScoringPolicy.HIGH_PERFORMER_ON_CRITICAL_REWARD,
        ScoringPolicy.SKILL_MISMATCH_PENALTY);
  }
}

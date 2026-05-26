package com.example.workforce.domain.service;

import com.example.workforce.domain.model.Job;
import com.example.workforce.domain.planning.WorkforceSchedule;
import com.example.workforce.domain.policy.ScoringPolicy;

/**
 * Prints an optimized workforce plan to the console (optional, for local debugging).
 */
public final class PlanPrinter {

  private PlanPrinter() {}

  public static void print(WorkforceSchedule schedule) {
    System.out.println();
    System.out.println("========== Optimized workforce plan ==========");
    System.out.printf("Final score: %s%n", schedule.getScore());
    System.out.println();
    System.out.printf(
        "%-6s %-28s %-14s %-10s %-22s %-12s%n",
        "Job ID", "Job title", "Required skill", "Critical", "Assigned staff", "Skill match");
    System.out.println("-".repeat(98));

    for (Job job : schedule.getJobList()) {
      var staff = job.getAssignedStaff();
      boolean skillMatch = staff != null && staff.hasSkill(job.getRequiredSkill());
      System.out.printf(
          "%-6s %-28s %-14s %-10s %-22s %-12s%n",
          job.getId(),
          job.getTitle(),
          job.getRequiredSkill(),
          job.isCritical() ? "yes" : "no",
          staff == null ? "(unassigned)" : staff.getName(),
          skillMatch ? "yes" : "no");
    }

    long criticalMatches =
        schedule.getJobList().stream()
            .filter(Job::isCritical)
            .filter(Job::isAssignedToHighPerformer)
            .count();
    long skillMismatches =
        schedule.getJobList().stream()
            .filter(job -> job.getAssignedStaff() != null)
            .filter(job -> !job.getAssignedStaff().hasSkill(job.getRequiredSkill()))
            .count();

    System.out.println();
    System.out.printf(
        "High performer on critical job: %d (soft +%d each)%n",
        criticalMatches, ScoringPolicy.HIGH_PERFORMER_ON_CRITICAL_REWARD);
    System.out.printf(
        "Skill mismatches: %d (hard -%d each)%n",
        skillMismatches, ScoringPolicy.SKILL_MISMATCH_PENALTY);
    System.out.println("==============================================");
  }
}

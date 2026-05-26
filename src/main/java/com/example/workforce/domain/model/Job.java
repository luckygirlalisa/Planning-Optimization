package com.example.workforce.domain.model;

import java.util.Objects;

import ai.timefold.solver.core.api.domain.entity.PlanningEntity;
import ai.timefold.solver.core.api.domain.variable.PlanningVariable;

/**
 * Work job (planning entity): the solver assigns {@link #assignedStaff}.
 */
@PlanningEntity
public class Job {

  /** Jobs with a deadline at or below this threshold (hours) are treated as critical. */
  public static final int CRITICAL_DEADLINE_HOURS = 48;

  private String id;
  private String title;
  private Skill requiredSkill;
  /** Hours remaining until the deadline (lower means more urgent). */
  private int hoursUntilDeadline;

  @PlanningVariable private Staff assignedStaff;

  public Job() {}

  public Job(String id, String title, Skill requiredSkill, int hoursUntilDeadline) {
    this.id = Objects.requireNonNull(id);
    this.title = Objects.requireNonNull(title);
    this.requiredSkill = Objects.requireNonNull(requiredSkill);
    this.hoursUntilDeadline = hoursUntilDeadline;
  }

  public String getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public Skill getRequiredSkill() {
    return requiredSkill;
  }

  public int getHoursUntilDeadline() {
    return hoursUntilDeadline;
  }

  public boolean isCritical() {
    return hoursUntilDeadline <= CRITICAL_DEADLINE_HOURS;
  }

  public Staff getAssignedStaff() {
    return assignedStaff;
  }

  public void setAssignedStaff(Staff assignedStaff) {
    this.assignedStaff = assignedStaff;
  }

  public boolean isAssignedToHighPerformer() {
    return assignedStaff != null && assignedStaff.isHighPerformer();
  }

  @Override
  public String toString() {
    return title + "(" + id + ")";
  }
}

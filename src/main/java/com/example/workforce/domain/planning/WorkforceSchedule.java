package com.example.workforce.domain.planning;

import java.util.List;

import com.example.workforce.domain.model.Job;
import com.example.workforce.domain.model.Staff;

import ai.timefold.solver.core.api.domain.solution.PlanningEntityCollectionProperty;
import ai.timefold.solver.core.api.domain.solution.PlanningScore;
import ai.timefold.solver.core.api.domain.solution.PlanningSolution;
import ai.timefold.solver.core.api.domain.solution.ProblemFactCollectionProperty;
import ai.timefold.solver.core.api.domain.valuerange.ValueRangeProvider;
import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;

/**
 * Planning solution: staff pool, jobs to assign, and current score.
 */
@PlanningSolution
public class WorkforceSchedule {

  @ProblemFactCollectionProperty
  @ValueRangeProvider
  private List<Staff> staffList;

  @PlanningEntityCollectionProperty private List<Job> jobList;

  @PlanningScore private HardSoftScore score;

  public WorkforceSchedule() {}

  public WorkforceSchedule(List<Staff> staffList, List<Job> jobList) {
    this.staffList = staffList;
    this.jobList = jobList;
  }

  public List<Staff> getStaffList() {
    return staffList;
  }

  public List<Job> getJobList() {
    return jobList;
  }

  public HardSoftScore getScore() {
    return score;
  }

  public void setScore(HardSoftScore score) {
    this.score = score;
  }
}

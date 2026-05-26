package com.example.workforce.application;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

import com.example.workforce.domain.model.Job;
import com.example.workforce.domain.model.Skill;
import com.example.workforce.domain.model.Staff;
import com.example.workforce.domain.planning.WorkforceSchedule;

/**
 * Builds a demo workforce scheduling problem instance.
 */
public final class DemoDataFactory {

  private DemoDataFactory() {}

  public static WorkforceSchedule createDemoSchedule() {
    List<Staff> staffList = new ArrayList<>();
    staffList.add(new Staff("S1", "Alice", EnumSet.of(Skill.JAVA, Skill.DEVOPS), 9));
    staffList.add(new Staff("S2", "Bob", EnumSet.of(Skill.PYTHON, Skill.DATA_ANALYSIS), 7));
    staffList.add(new Staff("S3", "Carol", EnumSet.of(Skill.JAVA, Skill.PYTHON), 8));
    staffList.add(new Staff("S4", "Dave", EnumSet.of(Skill.DEVOPS), 6));
    staffList.add(new Staff("S5", "Eve", EnumSet.of(Skill.DATA_ANALYSIS, Skill.PYTHON), 9));

    List<Job> jobList = new ArrayList<>();
    jobList.add(new Job("J1", "Payment gateway hotfix", Skill.JAVA, 24));
    jobList.add(new Job("J2", "Recommendation model iteration", Skill.PYTHON, 72));
    jobList.add(new Job("J3", "Production cluster scale-out", Skill.DEVOPS, 36));
    jobList.add(new Job("J4", "Quarterly business report", Skill.DATA_ANALYSIS, 120));
    jobList.add(new Job("J5", "Core API refactor", Skill.JAVA, 48));
    jobList.add(new Job("J6", "Log pipeline alert", Skill.DEVOPS, 12));
    jobList.add(new Job("J7", "User profile analysis", Skill.DATA_ANALYSIS, 40));
    jobList.add(new Job("J8", "Web crawler data cleaning", Skill.PYTHON, 18));
    jobList.add(new Job("J9", "Microservice dependency upgrade", Skill.JAVA, 96));
    jobList.add(new Job("J10", "A/B experiment dashboard", Skill.DATA_ANALYSIS, 30));

    return new WorkforceSchedule(staffList, jobList);
  }
}

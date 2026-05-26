package com.example.workforce.domain.model;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/**
 * Staff member (problem fact): skills and performance level.
 */
public class Staff {

  public static final int HIGH_PERFORMANCE_THRESHOLD = 8;

  private String id;
  private String name;
  private Set<Skill> skills;
  private int performanceLevel;

  public Staff() {}

  public Staff(String id, String name, Set<Skill> skills, int performanceLevel) {
    this.id = Objects.requireNonNull(id);
    this.name = Objects.requireNonNull(name);
    this.skills = skills == null ? EnumSet.noneOf(Skill.class) : EnumSet.copyOf(skills);
    this.performanceLevel = performanceLevel;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public Set<Skill> getSkills() {
    return Collections.unmodifiableSet(skills);
  }

  public int getPerformanceLevel() {
    return performanceLevel;
  }

  public boolean hasSkill(Skill skill) {
    return skills.contains(skill);
  }

  public boolean isHighPerformer() {
    return performanceLevel >= HIGH_PERFORMANCE_THRESHOLD;
  }

  @Override
  public String toString() {
    return name + "(" + id + ", perf=" + performanceLevel + ")";
  }
}

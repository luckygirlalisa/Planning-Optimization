package com.example.workforce.infrastructure.config;

import java.time.Duration;

import com.example.workforce.domain.model.Job;
import com.example.workforce.domain.planning.WorkforceSchedule;
import com.example.workforce.infrastructure.solver.WorkforceConstraintProvider;

import ai.timefold.solver.core.api.solver.SolverFactory;
import ai.timefold.solver.core.config.solver.SolverConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SolverConfiguration {

  @Bean
  public SolverFactory<WorkforceSchedule> solverFactory(
      @Value("${workforce.planning.solving-duration-minutes:1}") long solvingDurationMinutes) {
    return SolverFactory.create(
        new SolverConfig()
            .withSolutionClass(WorkforceSchedule.class)
            .withEntityClasses(Job.class)
            .withConstraintProviderClass(WorkforceConstraintProvider.class)
            .withTerminationSpentLimit(Duration.ofMinutes(solvingDurationMinutes)));
  }
}

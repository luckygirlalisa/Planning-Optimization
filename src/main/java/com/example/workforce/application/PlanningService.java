package com.example.workforce.application;

import com.example.workforce.application.api.PlanMapper;
import com.example.workforce.application.api.dto.PlanResponse;
import com.example.workforce.domain.planning.WorkforceSchedule;

import ai.timefold.solver.core.api.solver.SolverFactory;
import org.springframework.stereotype.Service;

/**
 * Application service: runs Timefold and maps the solution to API DTOs.
 */
@Service
public class PlanningService {

  private final SolverFactory<WorkforceSchedule> solverFactory;

  public PlanningService(SolverFactory<WorkforceSchedule> solverFactory) {
    this.solverFactory = solverFactory;
  }

  public PlanResponse solveDemoPlan() {
    WorkforceSchedule problem = DemoDataFactory.createDemoSchedule();
    WorkforceSchedule solution = solverFactory.buildSolver().solve(problem);
    return PlanMapper.toResponse(solution);
  }
}

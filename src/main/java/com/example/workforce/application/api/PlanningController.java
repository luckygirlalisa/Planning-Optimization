package com.example.workforce.application.api;

import com.example.workforce.application.PlanningService;
import com.example.workforce.application.api.dto.PlanResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API for optimized workforce plans.
 */
@RestController
@RequestMapping("/api/plan")
public class PlanningController {

  private final PlanningService planningService;

  public PlanningController(PlanningService planningService) {
    this.planningService = planningService;
  }

  /**
   * Runs the solver on demo data and returns the best plan found within the configured time limit.
   *
   * <p>Note: the default solving duration is 1 minute, so this request may take up to that long.
   */
  @GetMapping
  public PlanResponse getOptimizedPlan() {
    return planningService.solveDemoPlan();
  }
}

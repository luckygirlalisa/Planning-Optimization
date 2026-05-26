package com.example.workforce.application.api.dto;

public record JobAssignmentResponse(
    String jobId,
    String jobTitle,
    String requiredSkill,
    boolean critical,
    int hoursUntilDeadline,
    String assignedStaffId,
    String assignedStaffName,
    int assignedStaffPerformanceLevel,
    boolean skillMatch) {}

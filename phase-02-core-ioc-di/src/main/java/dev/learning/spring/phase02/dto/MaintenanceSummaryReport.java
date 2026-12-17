package dev.learning.spring.phase02.dto;

/**
 * MaintenanceSummaryReport
 */
public record MaintenanceSummaryReport(
    int totalRequests,
    int openRequests,
    int assignedRequests,
    int inProgressRequests,
    int resolvedRequests,
    int closedRequests
) {

}

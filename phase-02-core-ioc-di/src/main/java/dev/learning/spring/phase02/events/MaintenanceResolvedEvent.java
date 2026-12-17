package dev.learning.spring.phase02.events;

/**
 * Published when a maintenance request transitions to RESOLVED.
 */
public record MaintenanceResolvedEvent(
    String maintenanceId,
    String name,
    String reportedBy
) {
}

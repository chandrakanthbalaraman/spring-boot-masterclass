package dev.learning.spring.phase02.events;

/**
 * Published after a technician is linked to a maintenance request.
 */
public record TechnicianAssignedEvent(
    String maintenanceId,
    String technicianId,
    String technicianName,
    String reportedBy
) {
}

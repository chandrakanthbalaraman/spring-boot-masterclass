package dev.learning.spring.phase02.events;

/**
 * Published after a maintenance request is persisted.
 * Spring accepts plain POJO/record events — no need to extend ApplicationEvent.
 */
public record MaintenanceCreatedEvent(
    String maintenanceId,
    String name,
    String reportedBy
) {
}

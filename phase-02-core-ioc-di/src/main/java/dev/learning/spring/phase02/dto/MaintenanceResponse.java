package dev.learning.spring.phase02.dto;

import java.time.LocalDateTime;

import dev.learning.spring.phase02.enums.MaintenanceCategory;
import dev.learning.spring.phase02.enums.MaintenancePriority;
import dev.learning.spring.phase02.enums.MaintenanceStatus;

/**
 * MaintenanceResponse
 */
public record MaintenanceResponse(
    String id,
    String name,
    String description,
    MaintenanceStatus status,
    String location,
    MaintenanceCategory category,
    MaintenancePriority priority,
    String reportedBy,
    TechnicianResponse technician,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {

}

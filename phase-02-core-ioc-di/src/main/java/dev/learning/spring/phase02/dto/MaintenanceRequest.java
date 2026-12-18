package dev.learning.spring.phase02.dto;

import dev.learning.spring.phase02.enums.MaintenanceCategory;
import dev.learning.spring.phase02.enums.MaintenancePriority;
import dev.learning.spring.phase02.enums.MaintenanceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Maintenance
 */
public record MaintenanceRequest(
    String id,
    @NotBlank(message = "Name is required") String name,
    @NotBlank(message = "Description is required") String description,
    @NotNull(message = "Status is required") MaintenanceStatus status,
    @NotBlank(message = "Vehicle id is required") String location,
    @NotNull(message = "Category is required") MaintenanceCategory category,
    @NotNull(message = "Priority is required") MaintenancePriority priority,
    @NotBlank(message = "Reported by is required") String reportedBy

) {

}

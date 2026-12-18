package dev.learning.spring.phase02.dto;

import jakarta.validation.constraints.NotNull;

import dev.learning.spring.phase02.enums.MaintenanceStatus;

public record UpdateMaintenanceStatusRequest(
    @NotNull(message = "Status is required") MaintenanceStatus status
) {
}

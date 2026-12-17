package dev.learning.spring.phase02.dto;

import jakarta.validation.constraints.NotBlank;

public record AssignTechnicianRequest(
    @NotBlank(message = "Technician id is required") String technicianId
) {
}

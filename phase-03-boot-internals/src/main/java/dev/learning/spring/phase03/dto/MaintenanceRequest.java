package dev.learning.spring.phase03.dto;

import java.time.Duration;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MaintenanceRequest(
    UUID id,

    @NotBlank
    String facilityName,

    String description,

    @NotNull
    Duration duration
) {

}

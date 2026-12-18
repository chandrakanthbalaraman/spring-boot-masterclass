package dev.learning.spring.phase03.dto;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

public record MaintenanceResponse(
    UUID id,
    String facilityName,
    String description,
    Duration duration,
    Instant scheduledAt
) {

}

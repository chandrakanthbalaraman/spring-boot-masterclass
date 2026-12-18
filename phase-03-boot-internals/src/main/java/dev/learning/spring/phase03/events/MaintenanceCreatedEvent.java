package dev.learning.spring.phase03.events;

import java.util.UUID;

public record MaintenanceCreatedEvent(
    UUID id,
    String facilityName
) {

}

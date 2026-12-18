package dev.learning.spring.phase03.entity;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MaintenanceEntity {

    private UUID id;
    private String facilityName;
    private String description;
    private Duration duration;
    private Instant scheduledAt;


}

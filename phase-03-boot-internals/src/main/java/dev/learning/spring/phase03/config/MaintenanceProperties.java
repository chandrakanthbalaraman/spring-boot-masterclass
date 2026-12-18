package dev.learning.spring.phase03.config;

import java.time.Duration;

import org.hibernate.validator.constraints.time.DurationMin;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@ConfigurationProperties(prefix = "maintenance")
@Validated
public record MaintenanceProperties(
    boolean enabled,
    @NotBlank String facilityName,
    
    @NotNull
    @DurationMin(inclusive = false)
    Duration defaultDuration,


    @Min(0)
    @Max(10)
    int maxRetries

) {

}

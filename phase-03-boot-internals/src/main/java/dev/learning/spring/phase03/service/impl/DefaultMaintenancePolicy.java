package dev.learning.spring.phase03.service.impl;

import java.time.Duration;

import dev.learning.spring.phase03.config.MaintenanceProperties;
import dev.learning.spring.phase03.service.MaintenancePolicy;

public class DefaultMaintenancePolicy implements MaintenancePolicy {

    private final MaintenanceProperties maintenanceProperties;

    public DefaultMaintenancePolicy(MaintenanceProperties maintenanceProperties) {
        this.maintenanceProperties = maintenanceProperties;
    }

    @Override
    public Duration getDefaultDuration() {
        return maintenanceProperties.defaultDuration();
    }

    @Override
    public int getMaxRetries() {
        return maintenanceProperties.maxRetries();
    }

}

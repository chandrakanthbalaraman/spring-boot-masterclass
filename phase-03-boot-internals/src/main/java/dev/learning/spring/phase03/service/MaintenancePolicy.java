package dev.learning.spring.phase03.service;

import java.time.Duration;

public interface MaintenancePolicy {
    Duration getDefaultDuration();

    int getMaxRetries();

}

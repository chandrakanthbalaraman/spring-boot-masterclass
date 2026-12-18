package dev.learning.spring.phase02.config;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class MaintenanceConfiguration {

    /**
     * Shared Clock bean — inject this instead of calling LocalDateTime.now()
     * so tests can freeze time later.
     */
    @Bean
    Clock clock() {
        return Clock.systemDefaultZone();
    }
}

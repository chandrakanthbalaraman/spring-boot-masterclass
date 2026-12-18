package dev.learning.spring.phase03.config;

import java.time.Clock;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import dev.learning.spring.phase03.service.MaintenancePolicy;
import dev.learning.spring.phase03.service.impl.DefaultMaintenancePolicy;

@AutoConfiguration
@ConditionalOnClass(Clock.class)
@EnableConfigurationProperties(MaintenanceProperties.class)
@ConditionalOnProperty(
    prefix = "maintenance", 
    name = "enabled", 
    havingValue = "true"
)
public class MaintenanceAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(MaintenancePolicy.class)
    public MaintenancePolicy maintenancePolicy(MaintenanceProperties maintenanceProperties) {
        return new DefaultMaintenancePolicy(maintenanceProperties);
    }

}

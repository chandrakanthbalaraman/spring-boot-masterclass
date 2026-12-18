package dev.learning.spring.phase03.component;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import dev.learning.spring.phase03.config.MaintenanceProperties;

@Component
@Order(1)
public class ApplicationStartRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(ApplicationStartRunner.class);

    private final MaintenanceProperties maintenanceProperties;

    public ApplicationStartRunner(MaintenanceProperties maintenanceProperties) {
        this.maintenanceProperties = maintenanceProperties;
    }


    @Override
    public void run(ApplicationArguments args) throws Exception {
        logger.info("Application started");

        logger.info("Maintenance module enabled: {}", maintenanceProperties.enabled());

        logger.info("Maintenance module default duration: {}", maintenanceProperties.defaultDuration());

        logger.info("Maintenance module default duration: {}", maintenanceProperties.facilityName());

    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady(ApplicationReadyEvent event) {
        logger.info("Application ready");
    }
}

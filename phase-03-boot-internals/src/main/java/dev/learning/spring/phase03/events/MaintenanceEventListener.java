package dev.learning.spring.phase03.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceEventListener {

    private static final Logger logger = LoggerFactory.getLogger(MaintenanceEventListener.class);

    @EventListener
    public void onMaintenanceCreated(MaintenanceCreatedEvent event) {
        logger.info("Maintenance created: Id={}, FacilityName={}", event.id(), event.facilityName());
    }

}

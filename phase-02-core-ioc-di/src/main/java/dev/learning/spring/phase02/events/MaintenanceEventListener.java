package dev.learning.spring.phase02.events;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import dev.learning.spring.phase02.notification.NotificationService;

/**
 * Side effects for maintenance domain events (logging, notifications).
 * Keeps MaintenanceService focused on state changes; listeners react asynchronously
 * to the same thread by default (sync ApplicationEventMulticaster).
 */
@Component
public class MaintenanceEventListener {

    private static final Logger log = LoggerFactory.getLogger(MaintenanceEventListener.class);

    private final NotificationService notificationService;

    public MaintenanceEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void onMaintenanceCreated(MaintenanceCreatedEvent event) {
        log.info(
            "EVENT MaintenanceCreated | id={} | name={} | reportedBy={}",
            event.maintenanceId(),
            event.name(),
            event.reportedBy()
        );
        notificationService.send(
            event.reportedBy(),
            "Maintenance Created",
            "Your request '%s' (%s) was created".formatted(event.name(), event.maintenanceId())
        );
    }

    @EventListener
    public void onTechnicianAssigned(TechnicianAssignedEvent event) {
        log.info(
            "EVENT TechnicianAssigned | maintenanceId={} | technicianId={} | technicianName={}",
            event.maintenanceId(),
            event.technicianId(),
            event.technicianName()
        );
        notificationService.send(
            event.reportedBy(),
            "Maintenance Assigned",
            "Maintenance has been assigned to %s".formatted(event.technicianName())
        );
    }

    @EventListener
    public void onMaintenanceResolved(MaintenanceResolvedEvent event) {
        log.info(
            "EVENT MaintenanceResolved | id={} | name={} | reportedBy={}",
            event.maintenanceId(),
            event.name(),
            event.reportedBy()
        );
        notificationService.send(
            event.reportedBy(),
            "Maintenance Resolved",
            "Your request '%s' (%s) has been resolved".formatted(event.name(), event.maintenanceId())
        );
    }
}

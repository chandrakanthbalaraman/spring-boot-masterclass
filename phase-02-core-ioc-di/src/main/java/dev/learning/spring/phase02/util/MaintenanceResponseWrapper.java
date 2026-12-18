package dev.learning.spring.phase02.util;

import dev.learning.spring.phase02.dto.MaintenanceResponse;
import dev.learning.spring.phase02.dto.TechnicianResponse;
import dev.learning.spring.phase02.entity.MaintenanceEntity;

public final class MaintenanceResponseWrapper {

    private MaintenanceResponseWrapper() {
    }

    public static MaintenanceResponse wrap(MaintenanceEntity entity, TechnicianResponse technician) {
        return new MaintenanceResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getStatus(),
            entity.getLocation(),
            entity.getCategory(),
            entity.getPriority(),
            entity.getReportedBy(),
            technician,
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}

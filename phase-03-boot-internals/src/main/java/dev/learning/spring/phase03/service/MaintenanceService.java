package dev.learning.spring.phase03.service;

import java.util.List;
import java.util.UUID;

import dev.learning.spring.phase03.dto.MaintenanceRequest;
import dev.learning.spring.phase03.dto.MaintenanceResponse;

public interface MaintenanceService {

    MaintenanceResponse createMaintenance(MaintenanceRequest maintenanceRequest);

    MaintenanceResponse getMaintenanceById(UUID id);

    List<MaintenanceResponse> getAllMaintenances();

    MaintenanceResponse updateMaintenance(UUID id, MaintenanceRequest maintenanceRequest);

    void deleteMaintenanceById(UUID id);

}

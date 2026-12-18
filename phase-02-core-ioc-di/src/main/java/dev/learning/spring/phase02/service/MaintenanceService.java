package dev.learning.spring.phase02.service;

import java.util.List;

import dev.learning.spring.phase02.dto.MaintenanceRequest;
import dev.learning.spring.phase02.dto.MaintenanceResponse;
import dev.learning.spring.phase02.dto.MaintenanceSummaryReport;
import dev.learning.spring.phase02.enums.MaintenanceStatus;

public interface MaintenanceService {
    MaintenanceResponse createMaintenance(MaintenanceRequest maintenanceRequest);
    MaintenanceResponse getMaintenanceById(String id);
    List<MaintenanceResponse> getAllMaintenances();
    List<MaintenanceResponse> getMaintenancesByStatus(String status);
    MaintenanceResponse assignTechnician(String maintenanceId, String technicianId);
    MaintenanceResponse updateMaintenanceStatus(String maintenanceId, MaintenanceStatus status);
    MaintenanceSummaryReport getMaintenanceSummaryReport();
}

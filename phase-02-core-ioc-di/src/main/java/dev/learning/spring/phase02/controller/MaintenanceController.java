package dev.learning.spring.phase02.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.learning.spring.phase02.dto.MaintenanceRequest;
import dev.learning.spring.phase02.dto.MaintenanceResponse;
import dev.learning.spring.phase02.dto.MaintenanceSummaryReport;
import dev.learning.spring.phase02.service.MaintenanceService;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    @PostMapping
    public ResponseEntity<MaintenanceResponse> createMaintenance(@RequestBody MaintenanceRequest maintenance) {
        return ResponseEntity.ok(maintenanceService.createMaintenance(maintenance));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceResponse> getMaintenanceById(@PathVariable String id) {
        return ResponseEntity.ok(maintenanceService.getMaintenanceById(id));
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceResponse>> getAllMaintenances() {
        return ResponseEntity.ok(maintenanceService.getAllMaintenances());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<MaintenanceResponse>> getMaintenancesByStatus(@PathVariable String status) {
        return ResponseEntity.ok(maintenanceService.getMaintenancesByStatus(status));
    }

    @PostMapping("/{id}/assign")
    public ResponseEntity<MaintenanceResponse> assignTechnician(@PathVariable String id, @RequestBody String technicianId) {
        return ResponseEntity.ok(maintenanceService.assignTechnician(id, technicianId));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<MaintenanceResponse> updateMaintenanceStatus(@PathVariable String id, @RequestBody String status) {
        return ResponseEntity.ok(maintenanceService.updateMaintenanceStatus(id, status));
    }

    @GetMapping("/summary")
    public ResponseEntity<MaintenanceSummaryReport> getMaintenanceSummaryReport() {
        return ResponseEntity.ok(maintenanceService.getMaintenanceSummaryReport());
    }

}

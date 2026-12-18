package dev.learning.spring.phase03.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.learning.spring.phase03.dto.MaintenanceRequest;
import dev.learning.spring.phase03.dto.MaintenanceResponse;
import dev.learning.spring.phase03.service.MaintenanceService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/maintenances")
public class MaintenanceController {
    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }
    
    @PostMapping
    public ResponseEntity<MaintenanceResponse> createMaintenance(
        @Valid @RequestBody MaintenanceRequest maintenanceRequest
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(maintenanceService.createMaintenance(maintenanceRequest));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceResponse> getMaintenanceById(@PathVariable UUID id) {
        return ResponseEntity.ok(maintenanceService.getMaintenanceById(id));
    }

    @GetMapping
    public ResponseEntity<List<MaintenanceResponse>> getAllMaintenances() {
        return ResponseEntity.ok(maintenanceService.getAllMaintenances());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceResponse> updateMaintenance(
        @PathVariable UUID id,
        @Valid @RequestBody MaintenanceRequest maintenanceRequest
    ) {
        return ResponseEntity.ok(maintenanceService.updateMaintenance(id, maintenanceRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenanceById(@PathVariable UUID id) {
        maintenanceService.deleteMaintenanceById(id);
        return ResponseEntity.noContent().build();
    }
}

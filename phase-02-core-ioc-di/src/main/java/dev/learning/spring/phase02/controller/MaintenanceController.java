package dev.learning.spring.phase02.controller;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import dev.learning.spring.phase02.dto.AssignTechnicianRequest;
import dev.learning.spring.phase02.dto.MaintenanceRequest;
import dev.learning.spring.phase02.dto.MaintenanceResponse;
import dev.learning.spring.phase02.dto.MaintenanceSummaryReport;
import dev.learning.spring.phase02.dto.UpdateMaintenanceStatusRequest;
import dev.learning.spring.phase02.scope.OperatorWorkspace;
import dev.learning.spring.phase02.scope.ReportReferenceGenerator;
import dev.learning.spring.phase02.scope.RequestMetadata;
import dev.learning.spring.phase02.service.MaintenanceService;

@RestController
@RequestMapping("/maintenance")
public class MaintenanceController {

    private static final Logger log = LoggerFactory.getLogger(MaintenanceController.class);

    private final MaintenanceService maintenanceService;
    private final RequestMetadata requestMetadata;
    private final OperatorWorkspace operatorWorkspace;
    private final ObjectProvider<ReportReferenceGenerator> reportReferenceGenerator;

    public MaintenanceController(
            MaintenanceService maintenanceService,
            RequestMetadata requestMetadata,
            OperatorWorkspace operatorWorkspace,
            ObjectProvider<ReportReferenceGenerator> reportReferenceGenerator) {
        this.maintenanceService = maintenanceService;
        this.requestMetadata = requestMetadata;
        this.operatorWorkspace = operatorWorkspace;
        this.reportReferenceGenerator = reportReferenceGenerator;
    }

    @PostMapping
    public ResponseEntity<MaintenanceResponse> createMaintenance(@Valid @RequestBody MaintenanceRequest maintenance) {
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

    @PutMapping("/{id}/assign")
    public ResponseEntity<MaintenanceResponse> assignTechnician(
            @PathVariable String id,
            @Valid @RequestBody AssignTechnicianRequest request) {
        return ResponseEntity.ok(maintenanceService.assignTechnician(id, request.technicianId()));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<MaintenanceResponse> updateMaintenanceStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateMaintenanceStatusRequest request) {
        return ResponseEntity.ok(maintenanceService.updateMaintenanceStatus(id, request.status()));
    }

    @GetMapping("/summary")
    public ResponseEntity<MaintenanceSummaryReport> getMaintenanceSummaryReport(HttpServletRequest request) {
        if (requestMetadata.getRequestId() == null) {
            requestMetadata.setRequestId(UUID.randomUUID().toString().substring(0, 8));
        }
        requestMetadata.setPath(request.getRequestURI());

        String previousReportRef = operatorWorkspace.getLastReportReference();
        // Prototype: getObject() creates a fresh generator each call — compare two GETs.
        ReportReferenceGenerator generator = reportReferenceGenerator.getObject();
        operatorWorkspace.rememberLastReport(generator.getReference());

        log.info(
            "Summary report | path={} | requestId={} | reportRef={} | previousInSession={} | operator={}",
            requestMetadata.getPath(),
            requestMetadata.getRequestId(),
            generator.getReference(),
            previousReportRef,
            operatorWorkspace.getOperatorName()
        );

        return ResponseEntity.ok(maintenanceService.getMaintenanceSummaryReport());
    }

}

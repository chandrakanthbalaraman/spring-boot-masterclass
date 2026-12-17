package dev.learning.spring.phase02.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import dev.learning.spring.phase02.dto.MaintenanceRequest;
import dev.learning.spring.phase02.dto.MaintenanceResponse;
import dev.learning.spring.phase02.dto.MaintenanceSummaryReport;
import dev.learning.spring.phase02.dto.TechnicianResponse;
import dev.learning.spring.phase02.entity.MaintenanceEntity;
import dev.learning.spring.phase02.entity.TechnicianEntity;
import dev.learning.spring.phase02.enums.MaintenanceStatus;
import dev.learning.spring.phase02.events.MaintenanceCreatedEvent;
import dev.learning.spring.phase02.events.MaintenanceResolvedEvent;
import dev.learning.spring.phase02.events.TechnicianAssignedEvent;
import dev.learning.spring.phase02.exception.InvalidMaintenanceStatusTransitionException;
import dev.learning.spring.phase02.exception.MaintenanceNotFoundException;
import dev.learning.spring.phase02.exception.TechnicianNotFoundException;
import dev.learning.spring.phase02.repository.MaintenanceRepository;
import dev.learning.spring.phase02.repository.TechnicianRepository;
import dev.learning.spring.phase02.service.MaintenanceService;
import dev.learning.spring.phase02.util.MaintenanceResponseWrapper;
import dev.learning.spring.phase02.util.TechnicianResponseWrapper;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

	private final MaintenanceRepository maintenanceRepository;
	private final TechnicianRepository technicianRepository;
	private final ApplicationEventPublisher eventPublisher;

	public MaintenanceServiceImpl(
			MaintenanceRepository maintenanceRepository,
			TechnicianRepository technicianRepository,
			ApplicationEventPublisher eventPublisher) {
		this.maintenanceRepository = maintenanceRepository;
		this.technicianRepository = technicianRepository;
		this.eventPublisher = eventPublisher;
	}

	@Override
	public MaintenanceResponse createMaintenance(MaintenanceRequest maintenanceRequest) {
		MaintenanceEntity maintenanceEntity = MaintenanceEntity.builder()
			.id(UUID.randomUUID().toString())
			.name(maintenanceRequest.name())
			.description(maintenanceRequest.description())
			.status(maintenanceRequest.status())
			.location(maintenanceRequest.location())
			.category(maintenanceRequest.category())
			.reportedBy(maintenanceRequest.reportedBy())
			.createdAt(LocalDateTime.now())
			.build();
		MaintenanceEntity savedMaintenanceEntity = maintenanceRepository.save(maintenanceEntity);
		eventPublisher.publishEvent(new MaintenanceCreatedEvent(
			savedMaintenanceEntity.getId(),
			savedMaintenanceEntity.getName(),
			savedMaintenanceEntity.getReportedBy()
		));
		return MaintenanceResponseWrapper.wrap(savedMaintenanceEntity, null);
	}

	@Override
	public MaintenanceResponse getMaintenanceById(String id) {
		return maintenanceRepository.findById(id)
			.map(this::toResponse)
			.orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found"));
	}

	@Override
	public List<MaintenanceResponse> getAllMaintenances() {
		return maintenanceRepository.findAll()
			.stream()
			.map(this::toResponse)
			.toList();
	}

	@Override
	public List<MaintenanceResponse> getMaintenancesByStatus(String status) {
		return maintenanceRepository.findAll()
			.stream()
			.filter(maintenance -> maintenance.getStatus().equals(MaintenanceStatus.valueOf(status)))
			.map(this::toResponse)
			.toList();
	}

	@Override
	public MaintenanceResponse assignTechnician(String maintenanceId, String technicianId) {
		MaintenanceEntity maintenanceEntity = maintenanceRepository.findById(maintenanceId)
			.orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found"));
		TechnicianEntity technicianEntity = technicianRepository.findById(technicianId)
			.orElseThrow(() -> new TechnicianNotFoundException("Technician not found"));
		maintenanceEntity.setTechnicianId(technicianId);
		maintenanceEntity.setStatus(MaintenanceStatus.ASSIGNED);
		maintenanceRepository.save(maintenanceEntity);

		eventPublisher.publishEvent(new TechnicianAssignedEvent(
			maintenanceEntity.getId(),
			technicianEntity.getId(),
			technicianEntity.getName(),
			maintenanceEntity.getReportedBy()
		));

		return MaintenanceResponseWrapper.wrap(maintenanceEntity, TechnicianResponseWrapper.wrap(technicianEntity));
	}

	@Override
	public MaintenanceResponse updateMaintenanceStatus(String maintenanceId, MaintenanceStatus requestedStatus) {
		MaintenanceEntity maintenanceEntity = maintenanceRepository.findById(maintenanceId)
			.orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found"));
		MaintenanceStatus currentStatus = maintenanceEntity.getStatus();
		allowedNext(currentStatus)
			.filter(requestedStatus::equals)
			.orElseThrow(() -> new InvalidMaintenanceStatusTransitionException(
				"Cannot change status from %s to %s".formatted(currentStatus, requestedStatus)));
		maintenanceEntity.setStatus(requestedStatus);
		maintenanceRepository.save(maintenanceEntity);

		if (requestedStatus == MaintenanceStatus.RESOLVED) {
			eventPublisher.publishEvent(new MaintenanceResolvedEvent(
				maintenanceEntity.getId(),
				maintenanceEntity.getName(),
				maintenanceEntity.getReportedBy()
			));
		}

		return toResponse(maintenanceEntity);
	}

	@Override
	public MaintenanceSummaryReport getMaintenanceSummaryReport() {
		List<MaintenanceEntity> maintenanceEntities = maintenanceRepository.findAll();
		int openRequests = countByStatus(maintenanceEntities, MaintenanceStatus.OPEN);
		int assignedRequests = countByStatus(maintenanceEntities, MaintenanceStatus.ASSIGNED);
		int inProgressRequests = countByStatus(maintenanceEntities, MaintenanceStatus.IN_PROGRESS);
		int resolvedRequests = countByStatus(maintenanceEntities, MaintenanceStatus.RESOLVED);
		int closedRequests = countByStatus(maintenanceEntities, MaintenanceStatus.CLOSED);
		return new MaintenanceSummaryReport(
			maintenanceEntities.size(),
			openRequests,
			assignedRequests,
			inProgressRequests,
			resolvedRequests,
			closedRequests
		);
	}

	private MaintenanceResponse toResponse(MaintenanceEntity maintenanceEntity) {
		return MaintenanceResponseWrapper.wrap(maintenanceEntity, findTechnician(maintenanceEntity.getTechnicianId()));
	}

	private TechnicianResponse findTechnician(String technicianId) {
		if (technicianId == null) {
			return null;
		}
		TechnicianEntity technicianEntity = technicianRepository.findById(technicianId)
			.orElseThrow(() -> new TechnicianNotFoundException("Technician not found"));
		return TechnicianResponseWrapper.wrap(technicianEntity);
	}

	private Optional<MaintenanceStatus> allowedNext(MaintenanceStatus currentStatus) {
		return switch (currentStatus) {
			case OPEN -> Optional.of(MaintenanceStatus.ASSIGNED);
			case ASSIGNED -> Optional.of(MaintenanceStatus.IN_PROGRESS);
			case IN_PROGRESS -> Optional.of(MaintenanceStatus.RESOLVED);
			case RESOLVED -> Optional.of(MaintenanceStatus.CLOSED);
			case CLOSED -> Optional.empty();
		};
	}

	private int countByStatus(List<MaintenanceEntity> maintenanceEntities, MaintenanceStatus status) {
		return (int) maintenanceEntities.stream()
			.filter(maintenance -> maintenance.getStatus() == status)
			.count();
	}

}

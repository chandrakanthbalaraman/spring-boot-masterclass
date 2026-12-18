package dev.learning.spring.phase03.service.impl;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import dev.learning.spring.phase03.dto.MaintenanceRequest;
import dev.learning.spring.phase03.dto.MaintenanceResponse;
import dev.learning.spring.phase03.entity.MaintenanceEntity;
import dev.learning.spring.phase03.events.MaintenanceCreatedEvent;
import dev.learning.spring.phase03.exception.MaintenanceException;
import dev.learning.spring.phase03.exception.MaintenanceNotFoundException;
import dev.learning.spring.phase03.repository.MaintenanceRepository;
import dev.learning.spring.phase03.service.MaintenancePolicy;
import dev.learning.spring.phase03.service.MaintenanceService;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final MaintenancePolicy maintenancePolicy;
    private final Clock clock;
    
    public MaintenanceServiceImpl(
        MaintenanceRepository maintenanceRepository, 
        ApplicationEventPublisher eventPublisher,
        MaintenancePolicy maintenancePolicy
    ) {
        this.maintenanceRepository = maintenanceRepository;
        this.eventPublisher = eventPublisher;
        this.clock = Clock.systemUTC();
        this.maintenancePolicy = maintenancePolicy;
    }

    @Override
    public MaintenanceResponse createMaintenance(MaintenanceRequest maintenanceRequest) {
        Duration duration = maintenanceRequest.duration() != null 
                                ? maintenanceRequest.duration() 
                                : maintenancePolicy.getDefaultDuration();

        if (duration.isZero() || duration.isNegative()) {
            throw new MaintenanceException(
                    "Maintenance duration must be positive"
            );
        }
        MaintenanceEntity maintenanceEntity = MaintenanceEntity.builder()
            .id(UUID.randomUUID())
            .facilityName(maintenanceRequest.facilityName())
            .description(maintenanceRequest.description())
            .duration(maintenanceRequest.duration())
            .scheduledAt(Instant.now(clock))
            .build();

        MaintenanceEntity savedMaintenanceEntity = maintenanceRepository.save(maintenanceEntity);
        eventPublisher.publishEvent(new MaintenanceCreatedEvent(
            savedMaintenanceEntity.getId(), 
            savedMaintenanceEntity.getFacilityName()
        ));
        return convertToResponse(savedMaintenanceEntity);
    }

    @Override
    public MaintenanceResponse getMaintenanceById(UUID id) {
        return maintenanceRepository.findById(id)
        .map(this::convertToResponse)
        .orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found with id: " + id));
            
    }

    @Override
    public List<MaintenanceResponse> getAllMaintenances() {
        return maintenanceRepository.findAll()
        .stream()
        .map(this::convertToResponse)
        .toList();
    }

    @Override
    public MaintenanceResponse updateMaintenance(UUID id, MaintenanceRequest maintenanceRequest) {
       
        MaintenanceEntity maintenanceEntity = maintenanceRepository.findById(id)
        .orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found with id: " + id));

        Duration duration = maintenanceRequest.duration() != null 
                                ? maintenanceRequest.duration() 
                                : maintenancePolicy.getDefaultDuration();

        if (duration.isZero() || duration.isNegative()) {
            throw new MaintenanceException(
                    "Maintenance duration must be positive"
            );
        }
        maintenanceEntity = MaintenanceEntity.builder()
            .id(id)
            .facilityName(maintenanceRequest.facilityName())
            .description(maintenanceRequest.description())
            .duration(maintenanceRequest.duration())
            .scheduledAt(Instant.now(clock))
            .build();

        return convertToResponse(maintenanceRepository.save(maintenanceEntity));
    }

    @Override
    public void deleteMaintenanceById(UUID id) {
        maintenanceRepository.findById(id)
            .orElseThrow(() -> new MaintenanceNotFoundException("Maintenance not found with id: " + id));
        maintenanceRepository.deleteById(id);
    }

    private MaintenanceResponse convertToResponse(MaintenanceEntity maintenanceEntity) {
        return new MaintenanceResponse(
            maintenanceEntity.getId(),
            maintenanceEntity.getFacilityName(),
            maintenanceEntity.getDescription(),
            maintenanceEntity.getDuration(),
            maintenanceEntity.getScheduledAt()
        );
    }

}
    
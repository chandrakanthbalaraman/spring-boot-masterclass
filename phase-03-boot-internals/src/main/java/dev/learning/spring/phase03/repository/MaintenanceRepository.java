package dev.learning.spring.phase03.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import dev.learning.spring.phase03.entity.MaintenanceEntity;

@Repository
public class MaintenanceRepository {
    private final ConcurrentHashMap<UUID, MaintenanceEntity> maintenanceEntities = new ConcurrentHashMap<>();

    public MaintenanceEntity save(MaintenanceEntity maintenanceEntity) {
        maintenanceEntities.put(maintenanceEntity.getId(), maintenanceEntity);
        return maintenanceEntity;
    }

    public Optional<MaintenanceEntity> findById(UUID id) {
        return Optional.ofNullable(maintenanceEntities.get(id))
                        .map(MaintenanceEntity.class::cast);
    }

    public List<MaintenanceEntity> findAll() {
        return new ArrayList<>(maintenanceEntities.values());
    }

    public void deleteById(UUID id) {
        maintenanceEntities.remove(id);
    }
    

}

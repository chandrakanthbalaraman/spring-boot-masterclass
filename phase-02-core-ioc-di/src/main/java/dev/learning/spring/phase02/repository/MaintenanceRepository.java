package dev.learning.spring.phase02.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import dev.learning.spring.phase02.entity.MaintenanceEntity;

@Repository
public class MaintenanceRepository {
    private final Map<String, MaintenanceEntity> maintenanceMap = new ConcurrentHashMap<>();

    public MaintenanceEntity save(MaintenanceEntity maintenance) {
        maintenanceMap.put(maintenance.getId(), maintenance);
        return maintenanceMap.get(maintenance.getId());
    }

    public Optional<MaintenanceEntity> findById(String id) {
        return Optional.ofNullable(maintenanceMap.get(id))
                        .map(MaintenanceEntity.class::cast);
    }

    public List<MaintenanceEntity> findAll() {
        return new ArrayList<>(maintenanceMap.values());
    }

    public void deleteById(String id) {
        maintenanceMap.remove(id);
    }

    public void deleteAll() {
        maintenanceMap.clear();
    }

    public Optional<MaintenanceEntity> update(MaintenanceEntity maintenance) {
        return Optional.ofNullable(maintenanceMap.put(maintenance.getId(), maintenance))
                        .map(MaintenanceEntity.class::cast);
    }
}

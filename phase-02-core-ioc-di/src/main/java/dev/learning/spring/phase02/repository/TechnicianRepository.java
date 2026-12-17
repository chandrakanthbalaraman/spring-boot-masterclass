package dev.learning.spring.phase02.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import dev.learning.spring.phase02.entity.TechnicianEntity;

@Repository
public class TechnicianRepository {
    private final Map<String, TechnicianEntity> technicianMap = new ConcurrentHashMap<>();

    public TechnicianEntity save(TechnicianEntity technician) {
        technicianMap.put(technician.getId(), technician);
        return technician;
    }

    public Optional<TechnicianEntity> findById(String id) {
        return Optional.ofNullable(technicianMap.get(id))
                        .map(TechnicianEntity.class::cast);
    }

    public List<TechnicianEntity> findAll() {
        return new ArrayList<>(technicianMap.values());
    }

    public void deleteById(String id) {
        technicianMap.remove(id);
    }

    public void deleteAll() {
        technicianMap.clear();
    }

    public Optional<TechnicianEntity> update(TechnicianEntity technician) {
        return Optional.ofNullable(technicianMap.put(technician.getId(), technician))
                        .map(TechnicianEntity.class::cast);
    }
    
}

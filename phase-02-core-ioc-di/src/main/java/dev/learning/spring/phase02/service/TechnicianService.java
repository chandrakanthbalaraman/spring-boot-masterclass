package dev.learning.spring.phase02.service;

import java.util.List;

import dev.learning.spring.phase02.dto.TechnicianRequest;
import dev.learning.spring.phase02.dto.TechnicianResponse;

/**
 * TechnicianService
 */
public interface TechnicianService {
    List<TechnicianResponse> getAllTechnicians();
    TechnicianResponse getTechnicianById(String id);
    TechnicianResponse createTechnician(TechnicianRequest technician);
    TechnicianResponse updateTechnician(String id, TechnicianRequest technician);
    void deleteTechnician(String id);

}

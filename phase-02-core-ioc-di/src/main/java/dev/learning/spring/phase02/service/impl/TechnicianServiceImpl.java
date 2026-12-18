package dev.learning.spring.phase02.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import dev.learning.spring.phase02.dto.TechnicianRequest;
import dev.learning.spring.phase02.dto.TechnicianResponse;
import dev.learning.spring.phase02.entity.TechnicianEntity;
import dev.learning.spring.phase02.exception.TechnicianNotFoundException;
import dev.learning.spring.phase02.repository.TechnicianRepository;
import dev.learning.spring.phase02.service.TechnicianService;
import dev.learning.spring.phase02.util.TechnicianResponseWrapper;

@Service
public class TechnicianServiceImpl implements TechnicianService {
    private final TechnicianRepository technicianRepository;

    public TechnicianServiceImpl(TechnicianRepository technicianRepository) {
        this.technicianRepository = technicianRepository;
    }

	@Override
	public List<TechnicianResponse> getAllTechnicians() {
		return technicianRepository.findAll()
			.stream()
			.map(TechnicianResponseWrapper::wrap)
			.toList();
	}

	@Override
    public TechnicianResponse getTechnicianById(String id) {
        return technicianRepository.findById(id)
            .map(TechnicianResponseWrapper::wrap)
            .orElseThrow(() -> new TechnicianNotFoundException("Technician not found"));
	}

	@Override
	public TechnicianResponse createTechnician(TechnicianRequest technician) {
		TechnicianEntity technicianEntity = TechnicianEntity.builder()
            .id(UUID.randomUUID().toString())
			.name(technician.name())
			.build();
		technicianRepository.save(technicianEntity);
		return TechnicianResponseWrapper.wrap(technicianEntity);
	}

	@Override
	public TechnicianResponse updateTechnician(String id, TechnicianRequest technician) {
		TechnicianEntity technicianEntity = technicianRepository.findById(id)
			.orElseThrow(() -> new TechnicianNotFoundException("Technician not found"));
		technicianEntity.setName(technician.name());
		technicianRepository.save(technicianEntity);
		return TechnicianResponseWrapper.wrap(technicianEntity);
	}

	@Override
	public void deleteTechnician(String id) {
		technicianRepository.findById(id)
			.orElseThrow(() -> new TechnicianNotFoundException("Technician not found"));
		technicianRepository.deleteById(id);
	}

}

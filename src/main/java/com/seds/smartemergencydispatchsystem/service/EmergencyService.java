package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.enums.EmergencyStatus;
import com.seds.smartemergencydispatchsystem.enums.EmergencyType;
import com.seds.smartemergencydispatchsystem.exception.ResourceNotFoundException;
import com.seds.smartemergencydispatchsystem.repository.EmergencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * OOP Pillar: ENCAPSULATION
 *
 * All emergency request business logic is encapsulated in this service.
 * Controllers never touch the repository directly.
 */
@Service
public class EmergencyService {

    private final EmergencyRepository emergencyRepository;

    @Autowired
    public EmergencyService(EmergencyRepository emergencyRepository) {
        this.emergencyRepository = emergencyRepository;
    }

    public EmergencyRequest reportEmergency(String location, EmergencyType type,
                                            String description, String reporterName,
                                            String reporterContact, int priorityLevel) {
        EmergencyRequest request = new EmergencyRequest(
                location, type, description, reporterName, reporterContact, priorityLevel);
        return emergencyRepository.save(request);
    }

    public List<EmergencyRequest> getAllEmergencies() {
        return emergencyRepository.findAllByOrderByPriorityLevelAscCreatedAtAsc();
    }

    public List<EmergencyRequest> getPendingEmergencies() {
        return emergencyRepository.findByStatus(EmergencyStatus.PENDING);
    }

    public EmergencyRequest getById(Long id) {
        return emergencyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Emergency request not found: " + id));
    }

    public EmergencyRequest updateStatus(Long id, EmergencyStatus status) {
        EmergencyRequest req = getById(id);
        req.setStatus(status);
        return emergencyRepository.save(req);
    }
}
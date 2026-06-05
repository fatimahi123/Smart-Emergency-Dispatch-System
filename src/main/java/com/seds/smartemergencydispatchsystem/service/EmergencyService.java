//package com.seds.smartemergencydispatchsystem.service;
//
//public class EmergencyService {
//}


package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.repository.EmergencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmergencyService {

    @Autowired
    private EmergencyRepository emergencyRepository;

    public EmergencyRequest createEmergencyRequest(EmergencyRequest request) {
        request.setStatus("PENDING");
        return emergencyRepository.save(request);
    }
    public List<EmergencyRequest> getAllEmergencies() {
        return emergencyRepository.findAll();
    }
}
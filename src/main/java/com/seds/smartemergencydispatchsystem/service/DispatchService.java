//package com.seds.smartemergencydispatchsystem.service;
//
//public class DispatchService {
//}


package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.entity.Unit;
import com.seds.smartemergencydispatchsystem.repository.DispatchLogRepository;
import com.seds.smartemergencydispatchsystem.repository.EmergencyRepository;
import com.seds.smartemergencydispatchsystem.repository.UnitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DispatchService {

    @Autowired
    private EmergencyRepository emergencyRepository;

    @Autowired
    private UnitRepository unitRepository;

    @Autowired
    private DispatchLogRepository dispatchLogRepository;

    public DispatchLog autoDispatch(Long emergencyId) {

        EmergencyRequest request = emergencyRepository.findById(emergencyId)
                .orElseThrow(() -> new RuntimeException("Emergency request not found!"));

        List<Unit> availableUnits = unitRepository.findByAvailableTrue();

        if (availableUnits.isEmpty()) {
            throw new RuntimeException("Dispatch failed: No available rescue units at the moment!");
        }

        Unit assignedUnit = availableUnits.get(0);

        request.setStatus("DISPATCHED");
        assignedUnit.setAvailable(false);

        emergencyRepository.save(request);
        unitRepository.save(assignedUnit);

        DispatchLog log = new DispatchLog(request, assignedUnit, LocalDateTime.now());
        return dispatchLogRepository.save(log);
    }
}
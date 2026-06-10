package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.entity.RescueUnit;
import com.seds.smartemergencydispatchsystem.enums.EmergencyStatus;
import com.seds.smartemergencydispatchsystem.enums.UnitStatus;
import com.seds.smartemergencydispatchsystem.exception.NoUnitsAvailableException;
import com.seds.smartemergencydispatchsystem.exception.ResourceNotFoundException;
import com.seds.smartemergencydispatchsystem.repository.DispatchLogRepository;
import com.seds.smartemergencydispatchsystem.repository.RescueUnitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * OOP Pillar: ALL FOUR PILLARS
 *
 * ABSTRACTION    — implements the Dispatchable interface; callers depend only
 *                  on the interface, not this concrete class.
 * ENCAPSULATION  — all dispatch logic is hidden inside this service; state
 *                  changes flow only through its public methods.
 * INHERITANCE    — DispatchLog extends BaseEntity (audit fields inherited).
 * POLYMORPHISM   — dispatch() calls rescueUnit.getUnitCategory() and
 *                  getSpecialty() at runtime; the actual subclass type
 *                  (AmbulanceUnit, FireTruckUnit …) determines the result.
 */
@Service
@Transactional
public class DispatchService implements Dispatchable {

    private final EmergencyService emergencyService;
    private final RescueUnitRepository unitRepository;
    private final DispatchLogRepository dispatchLogRepository;

    @Autowired
    public DispatchService(EmergencyService emergencyService,
                           RescueUnitRepository unitRepository,
                           DispatchLogRepository dispatchLogRepository) {
        this.emergencyService = emergencyService;
        this.unitRepository = unitRepository;
        this.dispatchLogRepository = dispatchLogRepository;
    }

    /**
     * POLYMORPHISM: Tries to find a type-matched unit first, then falls back
     * to any available unit. Calls unit.getUnitCategory() polymorphically.
     */
    @Override
    public DispatchLog dispatch(EmergencyRequest request) {

        // Prefer a unit whose type matches the emergency's required type
        String requiredType = request.getEmergencyType().getRequiredUnitType();
        List<RescueUnit> matchedUnits =
                unitRepository.findByUnitTypeAndStatus(requiredType, UnitStatus.AVAILABLE);

        RescueUnit unit;
        if (!matchedUnits.isEmpty()) {
            unit = matchedUnits.get(0);
        } else {
            // FALLBACK: any available unit
            List<RescueUnit> anyAvailable =
                    unitRepository.findByStatus(UnitStatus.AVAILABLE);
            if (anyAvailable.isEmpty()) {
                throw new NoUnitsAvailableException(
                        "No rescue units available for dispatch. All units are currently occupied.");
            }
            unit = anyAvailable.get(0);
        }

        // Update states
        request.setStatus(EmergencyStatus.DISPATCHED);
        unit.setStatus(UnitStatus.DISPATCHED);
        unitRepository.save(unit);
        emergencyService.updateStatus(request.getId(), EmergencyStatus.DISPATCHED);

        // POLYMORPHISM: getUnitCategory() resolves to the concrete subclass at runtime
        String notes = "Dispatched " + unit.getUnitCategory()
                + " '" + unit.getUnitName() + "' "
                + "| Specialty: " + unit.getSpecialty();

        DispatchLog log = new DispatchLog(request, unit, notes);
        return dispatchLogRepository.save(log);
    }

    @Override
    public DispatchLog resolve(Long dispatchLogId, String outcome) {
        DispatchLog log = dispatchLogRepository.findById(dispatchLogId)
                .orElseThrow(() -> new ResourceNotFoundException("Dispatch log not found: " + dispatchLogId));

        log.setOutcome(outcome);
        log.getRescueUnit().setStatus(UnitStatus.AVAILABLE);
        unitRepository.save(log.getRescueUnit());
        emergencyService.updateStatus(log.getEmergencyRequest().getId(), EmergencyStatus.RESOLVED);

        return dispatchLogRepository.save(log);
    }

    public List<DispatchLog> getAllLogs() {
        return dispatchLogRepository.findAll();
    }

    public List<DispatchLog> getLogsForEmergency(Long emergencyId) {
        return dispatchLogRepository.findByEmergencyRequestId(emergencyId);
    }
}
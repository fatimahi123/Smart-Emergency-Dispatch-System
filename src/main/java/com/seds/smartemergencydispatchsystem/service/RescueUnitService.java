package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.*;
import com.seds.smartemergencydispatchsystem.enums.UnitStatus;
import com.seds.smartemergencydispatchsystem.exception.ResourceNotFoundException;
import com.seds.smartemergencydispatchsystem.repository.RescueUnitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * OOP Pillar: ENCAPSULATION + POLYMORPHISM
 *
 * Service layer encapsulates all business logic for rescue unit management.
 * The createUnit() method demonstrates POLYMORPHISM: it creates different
 * concrete RescueUnit subclasses based on the unitType string — the caller
 * only works with the RescueUnit abstraction.
 */
@Service
public class RescueUnitService {

    private final RescueUnitRepository unitRepository;

    @Autowired
    public RescueUnitService(RescueUnitRepository unitRepository) {
        this.unitRepository = unitRepository;
    }

    /**
     * POLYMORPHISM: Factory pattern — creates the correct concrete subclass
     * based on unitType at runtime.
     */
    public RescueUnit createUnit(String unitName, String unitType, String location) {
        RescueUnit unit = switch (unitType.toUpperCase()) {
            case "AMBULANCE"    -> new AmbulanceUnit(unitName, location);
            case "FIRE_TRUCK"   -> new FireTruckUnit(unitName, location);
            case "POLICE_CAR"   -> new PoliceUnit(unitName, location);
            case "RESCUE_TEAM"  -> new RescueTeamUnit(unitName, location);
            default             -> throw new IllegalArgumentException("Unknown unit type: " + unitType);
        };
        return unitRepository.save(unit);
    }

    public List<RescueUnit> getAllUnits() {
        return unitRepository.findAll();
    }

    public List<RescueUnit> getAvailableUnits() {
        return unitRepository.findByStatus(UnitStatus.AVAILABLE);
    }

    public RescueUnit getUnitById(Long id) {
        return unitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rescue unit not found with id: " + id));
    }

    public RescueUnit updateUnitStatus(Long id, UnitStatus status) {
        RescueUnit unit = getUnitById(id);
        unit.setStatus(status);
        return unitRepository.save(unit);
    }

    public void deleteUnit(Long id) {
        getUnitById(id); // throws if not found
        unitRepository.deleteById(id);
    }
}
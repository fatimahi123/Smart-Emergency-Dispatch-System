//package com.seds.smartemergencydispatchsystem.service;
//
//public class UnitService {
//}


package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.Unit;
import com.seds.smartemergencydispatchsystem.repository.UnitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UnitService {

    @Autowired
    private UnitRepository unitRepository;

    public Unit addUnit(Unit unit) {
        unit.setAvailable(true);
        return unitRepository.save(unit);
    }

    public List<Unit> getAllUnits() {
        return unitRepository.findAll();
    }
}
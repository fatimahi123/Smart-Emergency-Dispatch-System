package com.seds.smartemergencydispatchsystem.repository;

import com.seds.smartemergencydispatchsystem.entity.RescueUnit;
import com.seds.smartemergencydispatchsystem.enums.UnitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RescueUnitRepository extends JpaRepository<RescueUnit, Long> {

    List<RescueUnit> findByStatus(UnitStatus status);

    List<RescueUnit> findByUnitTypeAndStatus(String unitType, UnitStatus status);

    List<RescueUnit> findByUnitType(String unitType);
}
package com.seds.smartemergencydispatchsystem.repository;

import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.enums.EmergencyStatus;
import com.seds.smartemergencydispatchsystem.enums.EmergencyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmergencyRepository extends JpaRepository<EmergencyRequest, Long> {

    List<EmergencyRequest> findByStatus(EmergencyStatus status);

    List<EmergencyRequest> findByEmergencyType(EmergencyType type);

    List<EmergencyRequest> findAllByOrderByPriorityLevelAscCreatedAtAsc();
}
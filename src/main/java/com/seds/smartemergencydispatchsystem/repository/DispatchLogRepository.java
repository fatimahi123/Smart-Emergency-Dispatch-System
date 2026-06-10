package com.seds.smartemergencydispatchsystem.repository;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DispatchLogRepository extends JpaRepository<DispatchLog, Long> {

    List<DispatchLog> findByEmergencyRequestId(Long emergencyRequestId);
}
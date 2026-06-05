//package com.seds.smartemergencydispatchsystem.repository;
//
//public class DispatchLogRepository {
//}


package com.seds.smartemergencydispatchsystem.repository;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DispatchLogRepository extends JpaRepository<DispatchLog, Long> {
}
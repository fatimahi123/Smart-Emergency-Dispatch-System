//package com.seds.smartemergencydispatchsystem.repository;
//
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class EmergencyRepository {
//}


package com.seds.smartemergencydispatchsystem.repository;

import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmergencyRepository extends JpaRepository<EmergencyRequest, Long> {
}
//package com.seds.smartemergencydispatchsystem.Controller;
//
//public class EmergencyController {
//}


package com.seds.smartemergencydispatchsystem.Controller;

import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.service.EmergencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/emergencies")
public class EmergencyController {

    @Autowired
    private EmergencyService emergencyService;

    @PostMapping("/report")
    public ResponseEntity<EmergencyRequest> reportEmergency(@RequestBody EmergencyRequest request) {
        EmergencyRequest processedRequest = emergencyService.createEmergencyRequest(request);
        return new ResponseEntity<>(processedRequest, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EmergencyRequest>> getAllEmergencies() {
        List<EmergencyRequest> list = emergencyService.getAllEmergencies();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
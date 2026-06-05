//package com.seds.smartemergencydispatchsystem.Controller;
//
//public class DispatchController {
//}


package com.seds.smartemergencydispatchsystem.Controller;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import com.seds.smartemergencydispatchsystem.service.DispatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {

    @Autowired
    private DispatchService dispatchService;

    @PostMapping("/assign/{emergencyId}")
    public ResponseEntity<DispatchLog> assignUnit(@PathVariable Long emergencyId) {
        DispatchLog log = dispatchService.autoDispatch(emergencyId);
        return new ResponseEntity<>(log, HttpStatus.OK);
    }
}
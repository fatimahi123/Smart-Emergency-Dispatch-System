package com.seds.smartemergencydispatchsystem.Controller;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.service.DispatchService;
import com.seds.smartemergencydispatchsystem.service.EmergencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dispatch")
public class DispatchController {

    private final DispatchService dispatchService;
    private final EmergencyService emergencyService;

    @Autowired
    public DispatchController(DispatchService dispatchService, EmergencyService emergencyService) {
        this.dispatchService = dispatchService;
        this.emergencyService = emergencyService;
    }

    @PostMapping("/assign/{emergencyId}")
    public ResponseEntity<DispatchLog> assign(@PathVariable Long emergencyId) {
        EmergencyRequest request = emergencyService.getById(emergencyId);
        DispatchLog log = dispatchService.dispatch(request);
        return ResponseEntity.ok(log);
    }

    @PostMapping("/resolve/{logId}")
    public ResponseEntity<DispatchLog> resolve(
            @PathVariable Long logId, @RequestBody Map<String, String> body) {
        String outcome = body.getOrDefault("outcome", "Resolved");
        return ResponseEntity.ok(dispatchService.resolve(logId, outcome));
    }

    @GetMapping("/logs")
    public ResponseEntity<List<DispatchLog>> getAllLogs() {
        return ResponseEntity.ok(dispatchService.getAllLogs());
    }

    @GetMapping("/logs/emergency/{emergencyId}")
    public ResponseEntity<List<DispatchLog>> getLogsForEmergency(@PathVariable Long emergencyId) {
        return ResponseEntity.ok(dispatchService.getLogsForEmergency(emergencyId));
    }
}
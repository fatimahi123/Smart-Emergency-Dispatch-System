package com.seds.smartemergencydispatchsystem.Controller;

import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;
import com.seds.smartemergencydispatchsystem.enums.EmergencyStatus;
import com.seds.smartemergencydispatchsystem.enums.EmergencyType;
import com.seds.smartemergencydispatchsystem.service.EmergencyService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/emergencies")
public class EmergencyController {

    private final EmergencyService emergencyService;

    @Autowired
    public EmergencyController(EmergencyService emergencyService) {
        this.emergencyService = emergencyService;
    }

    @PostMapping("/report")
    public ResponseEntity<EmergencyRequest> report(@RequestBody Map<String, Object> body) {
        String location      = (String) body.get("location");
        String typeStr       = (String) body.get("emergencyType");
        String description   = (String) body.getOrDefault("description", "");
        String reporterName  = (String) body.getOrDefault("reporterName", "Anonymous");
        String reporterContact = (String) body.getOrDefault("reporterContact", "");
        int priority         = body.containsKey("priorityLevel")
                ? Integer.parseInt(body.get("priorityLevel").toString()) : 2;

        EmergencyType type = EmergencyType.valueOf(typeStr.toUpperCase());
        EmergencyRequest req = emergencyService.reportEmergency(
                location, type, description, reporterName, reporterContact, priority);
        return new ResponseEntity<>(req, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<EmergencyRequest>> getAll() {
        return ResponseEntity.ok(emergencyService.getAllEmergencies());
    }

    @GetMapping("/pending")
    public ResponseEntity<List<EmergencyRequest>> getPending() {
        return ResponseEntity.ok(emergencyService.getPendingEmergencies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmergencyRequest> getById(@PathVariable Long id) {
        return ResponseEntity.ok(emergencyService.getById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EmergencyRequest> updateStatus(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        EmergencyStatus status = EmergencyStatus.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(emergencyService.updateStatus(id, status));
    }
}
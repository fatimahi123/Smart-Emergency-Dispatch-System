package com.seds.smartemergencydispatchsystem.Controller;

import com.seds.smartemergencydispatchsystem.entity.RescueUnit;
import com.seds.smartemergencydispatchsystem.enums.UnitStatus;
import com.seds.smartemergencydispatchsystem.service.RescueUnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/units")
public class UnitController {

    private final RescueUnitService unitService;

    @Autowired
    public UnitController(RescueUnitService unitService) {
        this.unitService = unitService;
    }

    @PostMapping("/add")
    public ResponseEntity<RescueUnit> addUnit(@RequestBody Map<String, String> body) {
        String unitName = body.get("unitName");
        String unitType = body.get("unitType");
        String location = body.getOrDefault("location", "Base Station");
        RescueUnit unit = unitService.createUnit(unitName, unitType, location);
        return new ResponseEntity<>(unit, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<RescueUnit>> getAll() {
        return ResponseEntity.ok(unitService.getAllUnits());
    }

    @GetMapping("/available")
    public ResponseEntity<List<RescueUnit>> getAvailable() {
        return ResponseEntity.ok(unitService.getAvailableUnits());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RescueUnit> getById(@PathVariable Long id) {
        return ResponseEntity.ok(unitService.getUnitById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RescueUnit> updateStatus(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        UnitStatus status = UnitStatus.valueOf(body.get("status").toUpperCase());
        return ResponseEntity.ok(unitService.updateUnitStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnit(@PathVariable Long id) {
        unitService.deleteUnit(id);
        return ResponseEntity.noContent().build();
    }
}
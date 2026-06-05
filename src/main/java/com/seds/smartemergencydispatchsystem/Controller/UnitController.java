//package com.seds.smartemergencydispatchsystem.Controller;
//
//public class UnitController {
//}


package com.seds.smartemergencydispatchsystem.Controller;

import com.seds.smartemergencydispatchsystem.entity.Unit;
import com.seds.smartemergencydispatchsystem.service.UnitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/units")
public class UnitController {

    @Autowired
    private UnitService unitService;

    @PostMapping("/add")
    public ResponseEntity<Unit> addUnit(@RequestBody Unit unit) {
        Unit newUnit = unitService.addUnit(unit);
        return new ResponseEntity<>(newUnit, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Unit>> getAllUnits() {
        return new ResponseEntity<>(unitService.getAllUnits(), HttpStatus.OK);
    }
}
//package com.seds.smartemergencydispatchsystem.entity;
//
//public class DispatchLog {
//}


package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dispatch_logs")
public class DispatchLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "emergency_request_id")
    private EmergencyRequest emergencyRequest;

    @ManyToOne
    @JoinColumn(name = "unit_id")
    private Unit unit;

    private LocalDateTime dispatchTime;

    public DispatchLog() {}

    public DispatchLog(EmergencyRequest emergencyRequest, Unit unit, LocalDateTime dispatchTime) {
        this.emergencyRequest = emergencyRequest;
        this.unit = unit;
        this.dispatchTime = dispatchTime;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public EmergencyRequest getEmergencyRequest() { return emergencyRequest; }
    public void setEmergencyRequest(EmergencyRequest emergencyRequest) { this.emergencyRequest = emergencyRequest; }

    public Unit getUnit() { return unit; }
    public void setUnit(Unit unit) { this.unit = unit; }

    public LocalDateTime getDispatchTime() { return dispatchTime; }
    public void setDispatchTime(LocalDateTime dispatchTime) { this.dispatchTime = dispatchTime; }
}
package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.*;

/**
 * OOP Pillar: ENCAPSULATION + INHERITANCE
 *
 * Records the audit trail of every dispatch action.
 * Inherits createdAt/updatedAt from BaseEntity.
 */
@Entity
@Table(name = "dispatch_logs")
public class DispatchLog extends BaseEntity {

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "emergency_request_id", nullable = false)
    private EmergencyRequest emergencyRequest;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "rescue_unit_id", nullable = false)
    private RescueUnit rescueUnit;

    @Column
    private String notes;

    @Column
    private String outcome; // e.g. "Resolved", "Transferred", "Cancelled"

    public DispatchLog() {}

    public DispatchLog(EmergencyRequest emergencyRequest, RescueUnit rescueUnit, String notes) {
        this.emergencyRequest = emergencyRequest;
        this.rescueUnit = rescueUnit;
        this.notes = notes;
    }

    // --- Encapsulated Getters & Setters ---
    public EmergencyRequest getEmergencyRequest() { return emergencyRequest; }
    public void setEmergencyRequest(EmergencyRequest emergencyRequest) { this.emergencyRequest = emergencyRequest; }

    public RescueUnit getRescueUnit() { return rescueUnit; }
    public void setRescueUnit(RescueUnit rescueUnit) { this.rescueUnit = rescueUnit; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getOutcome() { return outcome; }
    public void setOutcome(String outcome) { this.outcome = outcome; }
}
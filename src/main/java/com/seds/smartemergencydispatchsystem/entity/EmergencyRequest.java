package com.seds.smartemergencydispatchsystem.entity;

import com.seds.smartemergencydispatchsystem.enums.EmergencyStatus;
import com.seds.smartemergencydispatchsystem.enums.EmergencyType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * OOP Pillar: ENCAPSULATION + INHERITANCE
 *
 * Inherits audit fields from BaseEntity.
 * All fields are private (ENCAPSULATION) — external code reads/writes only
 * through controlled getter/setter methods.
 */
@Entity
@Table(name = "emergency_requests")
public class EmergencyRequest extends BaseEntity {

    @NotBlank(message = "Location is required")
    @Column(nullable = false)
    private String location;

    @NotNull(message = "Emergency type is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmergencyType emergencyType;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmergencyStatus status;

    @Column
    private String reporterName;

    @Column
    private String reporterContact;

    @Column
    private int priorityLevel; // 1 = Critical, 2 = High, 3 = Medium, 4 = Low

    public EmergencyRequest() {}

    public EmergencyRequest(String location, EmergencyType emergencyType,
                            String description, String reporterName,
                            String reporterContact, int priorityLevel) {
        this.location = location;
        this.emergencyType = emergencyType;
        this.description = description;
        this.reporterName = reporterName;
        this.reporterContact = reporterContact;
        this.priorityLevel = priorityLevel;
        this.status = EmergencyStatus.PENDING;
    }

    // --- Encapsulated Getters & Setters ---
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public EmergencyType getEmergencyType() { return emergencyType; }
    public void setEmergencyType(EmergencyType emergencyType) { this.emergencyType = emergencyType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public EmergencyStatus getStatus() { return status; }
    public void setStatus(EmergencyStatus status) { this.status = status; }

    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }

    public String getReporterContact() { return reporterContact; }
    public void setReporterContact(String reporterContact) { this.reporterContact = reporterContact; }

    public int getPriorityLevel() { return priorityLevel; }
    public void setPriorityLevel(int priorityLevel) { this.priorityLevel = priorityLevel; }
}
package com.seds.smartemergencydispatchsystem.enums;

/**
 * OOP Pillar: ABSTRACTION
 * Tracks the lifecycle status of an emergency request.
 */
public enum EmergencyStatus {
    PENDING("Pending"),
    DISPATCHED("Dispatched"),
    IN_PROGRESS("In Progress"),
    RESOLVED("Resolved"),
    CANCELLED("Cancelled");

    private final String displayName;

    EmergencyStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
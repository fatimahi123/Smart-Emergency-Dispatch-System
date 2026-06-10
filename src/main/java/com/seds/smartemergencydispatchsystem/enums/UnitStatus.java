package com.seds.smartemergencydispatchsystem.enums;

/**
 * OOP Pillar: ABSTRACTION
 * Represents the lifecycle status of a rescue unit.
 */
public enum UnitStatus {
    AVAILABLE("Available"),
    DISPATCHED("Dispatched"),
    ON_SCENE("On Scene"),
    RETURNING("Returning"),
    MAINTENANCE("Under Maintenance");

    private final String displayName;

    UnitStatus(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
package com.seds.smartemergencydispatchsystem.enums;

/**
 * OOP Pillar: ABSTRACTION
 * Encapsulates the concept of emergency type with a display name and
 * the type of rescue unit that should handle it.
 */
public enum EmergencyType {
    FIRE("Fire Emergency", "FIRE_TRUCK"),
    MEDICAL("Medical Emergency", "AMBULANCE"),
    POLICE("Police Emergency", "POLICE_CAR"),
    RESCUE("Search & Rescue", "RESCUE_TEAM"),
    HAZMAT("Hazardous Materials", "HAZMAT_UNIT"),
    FLOOD("Flood Emergency", "BOAT_UNIT");

    private final String displayName;
    private final String requiredUnitType;

    EmergencyType(String displayName, String requiredUnitType) {
        this.displayName = displayName;
        this.requiredUnitType = requiredUnitType;
    }

    public String getDisplayName() { return displayName; }
    public String getRequiredUnitType() { return requiredUnitType; }
}
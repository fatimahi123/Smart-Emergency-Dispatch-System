package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * OOP Pillar: INHERITANCE + POLYMORPHISM
 */
@Entity
@DiscriminatorValue("RESCUE_TEAM")
public class RescueTeamUnit extends RescueUnit {

    public RescueTeamUnit() { super(); }

    public RescueTeamUnit(String unitName, String location) {
        super(unitName, "RESCUE_TEAM", location, 8);
    }

    @Override
    public String getUnitCategory() {
        return "Search & Rescue Unit";
    }

    @Override
    public String getSpecialty() {
        return "Urban Search & Rescue, Mountain Rescue, Collapsed Structure";
    }
}
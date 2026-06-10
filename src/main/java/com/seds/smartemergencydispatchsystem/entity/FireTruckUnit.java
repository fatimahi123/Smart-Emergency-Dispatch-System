package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * OOP Pillar: INHERITANCE + POLYMORPHISM
 */
@Entity
@DiscriminatorValue("FIRE_TRUCK")
public class FireTruckUnit extends RescueUnit {

    public FireTruckUnit() { super(); }

    public FireTruckUnit(String unitName, String location) {
        super(unitName, "FIRE_TRUCK", location, 6);
    }

    @Override
    public String getUnitCategory() {
        return "Fire Suppression Unit";
    }

    @Override
    public String getSpecialty() {
        return "Fire Suppression, Structural Firefighting, Ladder Rescue";
    }
}
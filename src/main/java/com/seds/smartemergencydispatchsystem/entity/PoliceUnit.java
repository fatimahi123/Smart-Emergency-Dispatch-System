package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * OOP Pillar: INHERITANCE + POLYMORPHISM
 */
@Entity
@DiscriminatorValue("POLICE_CAR")
public class PoliceUnit extends RescueUnit {

    public PoliceUnit() { super(); }

    public PoliceUnit(String unitName, String location) {
        super(unitName, "POLICE_CAR", location, 2);
    }

    @Override
    public String getUnitCategory() {
        return "Law Enforcement Unit";
    }

    @Override
    public String getSpecialty() {
        return "Public Safety, Crime Scene Securing, Traffic Control";
    }
}
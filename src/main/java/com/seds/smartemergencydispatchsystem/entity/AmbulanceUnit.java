package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

/**
 * OOP Pillar: INHERITANCE + POLYMORPHISM
 *
 * Inherits all common fields and behaviour from RescueUnit.
 * Overrides getUnitCategory() and getSpecialty() — POLYMORPHISM:
 * the same method name returns different values depending on which
 * concrete subclass is being used at runtime.
 */
@Entity
@DiscriminatorValue("AMBULANCE")
public class AmbulanceUnit extends RescueUnit {

    public AmbulanceUnit() { super(); }

    public AmbulanceUnit(String unitName, String location) {
        super(unitName, "AMBULANCE", location, 4);
    }

    @Override
    public String getUnitCategory() {
        return "Medical Emergency Unit";
    }

    @Override
    public String getSpecialty() {
        return "Advanced Life Support, Trauma Response, Patient Transport";
    }
}
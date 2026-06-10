package com.seds.smartemergencydispatchsystem.entity;

import com.seds.smartemergencydispatchsystem.enums.UnitStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * OOP Pillar: ABSTRACTION + INHERITANCE
 *
 * Abstract base class for all rescue unit types. It defines the common
 * structure and the abstract method getUnitCategory() which every concrete
 * subclass must provide — this is pure abstraction: what a unit IS without
 * specifying every detail of HOW it works.
 *
 * Concrete subclasses (AmbulanceUnit, FireTruckUnit, etc.) extend this class
 * and provide their own category label, demonstrating INHERITANCE.
 */
@Entity
@Table(name = "rescue_units")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "unit_discriminator", discriminatorType = DiscriminatorType.STRING)
public abstract class RescueUnit extends BaseEntity {

    @NotBlank(message = "Unit name is required")
    @Column(nullable = false)
    private String unitName;

    @NotBlank(message = "Unit type is required")
    @Column(nullable = false)
    private String unitType;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UnitStatus status;

    @Column
    private String location;

    @Column
    private int capacityPersonnel;

    protected RescueUnit() {}

    protected RescueUnit(String unitName, String unitType, String location, int capacityPersonnel) {
        this.unitName = unitName;
        this.unitType = unitType;
        this.status = UnitStatus.AVAILABLE;
        this.location = location;
        this.capacityPersonnel = capacityPersonnel;
    }

    /**
     * ABSTRACTION: Abstract method — every subclass must define its category.
     */
    public abstract String getUnitCategory();

    /**
     * ABSTRACTION: Abstract method — each unit type describes its specialty.
     */
    public abstract String getSpecialty();

    // --- Encapsulated Getters & Setters ---
    public String getUnitName() { return unitName; }
    public void setUnitName(String unitName) { this.unitName = unitName; }

    public String getUnitType() { return unitType; }
    public void setUnitType(String unitType) { this.unitType = unitType; }

    public UnitStatus getStatus() { return status; }
    public void setStatus(UnitStatus status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacityPersonnel() { return capacityPersonnel; }
    public void setCapacityPersonnel(int capacityPersonnel) { this.capacityPersonnel = capacityPersonnel; }

    public boolean isAvailable() {
        return this.status == UnitStatus.AVAILABLE;
    }
}
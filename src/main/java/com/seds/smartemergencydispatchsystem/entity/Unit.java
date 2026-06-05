//package com.seds.smartemergencydispatchsystem.entity;
//
//public class Unit {
//}

package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "units")
public class Unit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String unitType;
    private boolean available;

    public Unit() {}

    public Unit(String unitType, boolean available) {
        this.unitType = unitType;
        this.available = available;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUnitType() { return unitType; }
    public void setUnitType(String unitType) { this.unitType = unitType; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
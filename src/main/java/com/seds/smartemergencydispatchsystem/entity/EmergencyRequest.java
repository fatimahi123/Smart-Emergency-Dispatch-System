//package com.seds.smartemergencydispatchsystem.entity;
//
//public class EmergencyRequest {
//}

package com.seds.smartemergencydispatchsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "emergency_requests")
public class EmergencyRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;
    private String emergencyType;
    private String status;
    public EmergencyRequest() {}

    public EmergencyRequest(String location, String emergencyType, String status) {
        this.location = location;
        this.emergencyType = emergencyType;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEmergencyType() { return emergencyType; }
    public void setEmergencyType(String emergencyType) { this.emergencyType = emergencyType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

@Entity
@Table(name = "encounter_role")
public class EncounterRole extends BaseMocardMetadata {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "encounter_role_id")
    private Integer encounterRoleId;
    
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Getters and Setters
    public Integer getEncounterRoleId() { return encounterRoleId; }
    public void setEncounterRoleId(Integer encounterRoleId) { this.encounterRoleId = encounterRoleId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}


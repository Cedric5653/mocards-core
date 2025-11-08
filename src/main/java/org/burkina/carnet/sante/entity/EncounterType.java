package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * Entité EncounterType - Types de consultations
 */
@Entity
@Table(name = "encounter_type")
public class EncounterType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "encounter_type_id")
    private Integer encounterTypeId;
    
    @Column(name = "name", unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Getters and Setters
    public Integer getEncounterTypeId() { return encounterTypeId; }
    public void setEncounterTypeId(Integer encounterTypeId) { this.encounterTypeId = encounterTypeId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}


package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

/**
 * DTO pour la création d'une consultation (Encounter)
 */
public class EncounterCreateDTO {
    
    @NotNull(message = "Le encounterType est obligatoire")
    private Integer encounterTypeId;
    
    @NotNull(message = "Le patientId est obligatoire")
    private Integer patientId;
    
    private Integer locationId;
    
    private Integer formId;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public EncounterCreateDTO() {}
    
    // Getters and Setters
    public Integer getEncounterTypeId() {
        return encounterTypeId;
    }
    
    public void setEncounterTypeId(Integer encounterTypeId) {
        this.encounterTypeId = encounterTypeId;
    }
    
    public Integer getPatientId() {
        return patientId;
    }
    
    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }
    
    public Integer getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }
    
    public Integer getFormId() {
        return formId;
    }
    
    public void setFormId(Integer formId) {
        this.formId = formId;
    }
    
    public Integer getCreator() {
        return creator;
    }
    
    public void setCreator(Integer creator) {
        this.creator = creator;
    }
}


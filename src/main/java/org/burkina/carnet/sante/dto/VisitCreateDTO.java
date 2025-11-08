package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

/**
 * DTO pour la création d'une visite
 */
public class VisitCreateDTO {
    
    @NotNull(message = "Le patientId est obligatoire")
    private Integer patientId;
    
    private Integer visitType;
    
    private Integer locationId;
    
    private Integer indication;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public VisitCreateDTO() {}
    
    // Getters and Setters
    public Integer getPatientId() {
        return patientId;
    }
    
    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }
    
    public Integer getVisitType() {
        return visitType;
    }
    
    public void setVisitType(Integer visitType) {
        this.visitType = visitType;
    }
    
    public Integer getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }
    
    public Integer getIndication() {
        return indication;
    }
    
    public void setIndication(Integer indication) {
        this.indication = indication;
    }
    
    public Integer getCreator() {
        return creator;
    }
    
    public void setCreator(Integer creator) {
        this.creator = creator;
    }
}


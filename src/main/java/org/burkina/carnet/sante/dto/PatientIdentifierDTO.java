package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PatientIdentifierDTO {
    
    private Integer patientIdentifierId;
    
    @NotNull
    private Integer patientId;
    
    @NotNull
    private Integer identifierTypeId;
    
    @NotBlank
    @Size(max = 255)
    private String identifier;
    
    private Boolean preferred = false;
    
    private Integer locationId;
    
    private Boolean voided = false;
    
    private String voidReason;
    
    // Getters and Setters
    public Integer getPatientIdentifierId() { return patientIdentifierId; }
    public void setPatientIdentifierId(Integer patientIdentifierId) { this.patientIdentifierId = patientIdentifierId; }
    
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public Integer getIdentifierTypeId() { return identifierTypeId; }
    public void setIdentifierTypeId(Integer identifierTypeId) { this.identifierTypeId = identifierTypeId; }
    
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public Integer getLocationId() { return locationId; }
    public void setLocationId(Integer locationId) { this.locationId = locationId; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
}


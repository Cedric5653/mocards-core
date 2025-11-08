package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

public class PersonAttributeDTO {
    
    private Integer personAttributeId;
    
    @NotNull
    private Integer personId;
    
    @NotNull
    private Integer attributeTypeId;
    
    private String value;
    
    private Boolean preferred = false;
    
    private Boolean voided = false;
    
    private String voidReason;
    
    // Getters and Setters
    public Integer getPersonAttributeId() { return personAttributeId; }
    public void setPersonAttributeId(Integer personAttributeId) { this.personAttributeId = personAttributeId; }
    
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }
    
    public Integer getAttributeTypeId() { return attributeTypeId; }
    public void setAttributeTypeId(Integer attributeTypeId) { this.attributeTypeId = attributeTypeId; }
    
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
}


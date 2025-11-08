package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class RelationshipDTO {
    
    private Integer relationshipId;
    
    @NotNull
    private Integer personAId;
    
    @NotNull
    private Integer personBId;
    
    @NotNull
    private Integer relationshipTypeId;
    
    private LocalDate startDate;
    
    private LocalDate endDate;
    
    private Boolean voided = false;
    
    private String voidReason;
    
    // Getters and Setters
    public Integer getRelationshipId() { return relationshipId; }
    public void setRelationshipId(Integer relationshipId) { this.relationshipId = relationshipId; }
    
    public Integer getPersonAId() { return personAId; }
    public void setPersonAId(Integer personAId) { this.personAId = personAId; }
    
    public Integer getPersonBId() { return personBId; }
    public void setPersonBId(Integer personBId) { this.personBId = personBId; }
    
    public Integer getRelationshipTypeId() { return relationshipTypeId; }
    public void setRelationshipTypeId(Integer relationshipTypeId) { this.relationshipTypeId = relationshipTypeId; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
}


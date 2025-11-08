package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RelationshipTypeDTO {
    
    private Integer relationshipTypeId;
    
    @NotBlank
    @Size(max = 50)
    private String aIsToB;
    
    @NotBlank
    @Size(max = 50)
    private String bIsToA;
    
    private Boolean preferred = false;
    
    private Integer weight;
    
    @Size(max = 1000)
    private String description;
    
    private Boolean retired = false;
    
    // Getters and Setters
    public Integer getRelationshipTypeId() { return relationshipTypeId; }
    public void setRelationshipTypeId(Integer relationshipTypeId) { this.relationshipTypeId = relationshipTypeId; }
    
    public String getAIsToB() { return aIsToB; }
    public void setAIsToB(String aIsToB) { this.aIsToB = aIsToB; }
    
    public String getBIsToA() { return bIsToA; }
    public void setBIsToA(String bIsToA) { this.bIsToA = bIsToA; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public Integer getWeight() { return weight; }
    public void setWeight(Integer weight) { this.weight = weight; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }
}


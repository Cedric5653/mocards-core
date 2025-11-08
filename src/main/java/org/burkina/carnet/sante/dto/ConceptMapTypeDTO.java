package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

/**
 * DTO pour ConceptMapType
 */
public class ConceptMapTypeDTO {
    
    private Integer conceptMapTypeId;
    private String name;
    private String description;
    private Boolean isHidden;
    private Boolean retired;
    private String retireReason;
    private String uuid;
    private LocalDateTime dateCreated;
    
    // Constructeurs
    public ConceptMapTypeDTO() {}
    
    public ConceptMapTypeDTO(Integer conceptMapTypeId, String name, String description, 
                             Boolean isHidden, Boolean retired) {
        this.conceptMapTypeId = conceptMapTypeId;
        this.name = name;
        this.description = description;
        this.isHidden = isHidden;
        this.retired = retired;
    }
    
    // Getters et Setters
    public Integer getConceptMapTypeId() {
        return conceptMapTypeId;
    }
    
    public void setConceptMapTypeId(Integer conceptMapTypeId) {
        this.conceptMapTypeId = conceptMapTypeId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Boolean getIsHidden() {
        return isHidden;
    }
    
    public void setIsHidden(Boolean isHidden) {
        this.isHidden = isHidden;
    }
    
    public Boolean getRetired() {
        return retired;
    }
    
    public void setRetired(Boolean retired) {
        this.retired = retired;
    }
    
    public String getRetireReason() {
        return retireReason;
    }
    
    public void setRetireReason(String retireReason) {
        this.retireReason = retireReason;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
    
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }
    
    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }
}

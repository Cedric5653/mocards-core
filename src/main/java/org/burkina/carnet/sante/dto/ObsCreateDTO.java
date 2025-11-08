package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTO pour la création d'une observation
 */
public class ObsCreateDTO {
    
    @NotNull(message = "Le personId est obligatoire")
    private Integer personId;
    
    @NotNull(message = "Le conceptId est obligatoire")
    private Integer conceptId;
    
    private Integer encounterId;
    
    private Integer locationId;
    
    private Integer obsGroupId;
    
    // Valeurs selon le type de concept
    private String valueText;
    
    private Double valueNumeric;
    
    private LocalDateTime valueDatetime;
    
    private Integer valueCodedId;
    
    private Boolean valueBoolean;
    
    private String valueModifier;
    
    private LocalDateTime obsDatetime;
    
    private String accessionNumber;
    
    private String comment;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public ObsCreateDTO() {}
    
    // Getters and Setters
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }
    
    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }
    
    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }
    
    public Integer getLocationId() { return locationId; }
    public void setLocationId(Integer locationId) { this.locationId = locationId; }
    
    public Integer getObsGroupId() { return obsGroupId; }
    public void setObsGroupId(Integer obsGroupId) { this.obsGroupId = obsGroupId; }
    
    public String getValueText() { return valueText; }
    public void setValueText(String valueText) { this.valueText = valueText; }
    
    public Double getValueNumeric() { return valueNumeric; }
    public void setValueNumeric(Double valueNumeric) { this.valueNumeric = valueNumeric; }
    
    public LocalDateTime getValueDatetime() { return valueDatetime; }
    public void setValueDatetime(LocalDateTime valueDatetime) { this.valueDatetime = valueDatetime; }
    
    public Integer getValueCodedId() { return valueCodedId; }
    public void setValueCodedId(Integer valueCodedId) { this.valueCodedId = valueCodedId; }
    
    public Boolean getValueBoolean() { return valueBoolean; }
    public void setValueBoolean(Boolean valueBoolean) { this.valueBoolean = valueBoolean; }
    
    public String getValueModifier() { return valueModifier; }
    public void setValueModifier(String valueModifier) { this.valueModifier = valueModifier; }
    
    public LocalDateTime getObsDatetime() { return obsDatetime; }
    public void setObsDatetime(LocalDateTime obsDatetime) { this.obsDatetime = obsDatetime; }
    
    public String getAccessionNumber() { return accessionNumber; }
    public void setAccessionNumber(String accessionNumber) { this.accessionNumber = accessionNumber; }
    
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


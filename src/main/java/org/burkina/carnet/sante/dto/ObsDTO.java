package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO pour Obs - Observation médicale
 */
public class ObsDTO {
    
    private Integer obsId;
    
    // Relations dénormalisées
    private Integer personId;
    private String personName;
    
    private Integer encounterId;
    
    private Integer conceptId;
    private String conceptName;
    private String conceptDatatype;  // TEXT, NUMERIC, CODED, DATE, etc.
    
    private Integer formFieldId;  // Lien vers le champ du formulaire
    private String fieldName;
    
    // Valeurs (une seule sera renseignée selon conceptDatatype)
    private String valueText;
    private Double valueNumeric;
    private LocalDateTime valueDatetime;
    private Boolean valueBoolean;
    
    // Pour valeur CODED
    private Integer valueCodedId;
    private String valueCodedName;
    
    // Groupes d'observations
    private Integer obsGroupId;
    private List<ObsDTO> groupMembers;
    
    // Métadonnées
    private LocalDateTime obsDatetime;
    private String comment;
    private Integer creator;
    private LocalDateTime dateCreated;
    private Boolean voided;
    private Integer voidedBy;
    private LocalDateTime dateVoided;
    private String voidReason;
    private String uuid;
    
    // Constructeurs
    public ObsDTO() {}
    
    public ObsDTO(Integer obsId, Integer conceptId, String conceptName) {
        this.obsId = obsId;
        this.conceptId = conceptId;
        this.conceptName = conceptName;
    }
    
    // Getters et Setters
    public Integer getObsId() {
        return obsId;
    }
    
    public void setObsId(Integer obsId) {
        this.obsId = obsId;
    }
    
    public Integer getPersonId() {
        return personId;
    }
    
    public void setPersonId(Integer personId) {
        this.personId = personId;
    }
    
    public String getPersonName() {
        return personName;
    }
    
    public void setPersonName(String personName) {
        this.personName = personName;
    }
    
    public Integer getEncounterId() {
        return encounterId;
    }
    
    public void setEncounterId(Integer encounterId) {
        this.encounterId = encounterId;
    }
    
    public Integer getConceptId() {
        return conceptId;
    }
    
    public void setConceptId(Integer conceptId) {
        this.conceptId = conceptId;
    }
    
    public String getConceptName() {
        return conceptName;
    }
    
    public void setConceptName(String conceptName) {
        this.conceptName = conceptName;
    }
    
    public String getConceptDatatype() {
        return conceptDatatype;
    }
    
    public void setConceptDatatype(String conceptDatatype) {
        this.conceptDatatype = conceptDatatype;
    }
    
    public Integer getFormFieldId() {
        return formFieldId;
    }
    
    public void setFormFieldId(Integer formFieldId) {
        this.formFieldId = formFieldId;
    }
    
    public String getFieldName() {
        return fieldName;
    }
    
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }
    
    public String getValueText() {
        return valueText;
    }
    
    public void setValueText(String valueText) {
        this.valueText = valueText;
    }
    
    public Double getValueNumeric() {
        return valueNumeric;
    }
    
    public void setValueNumeric(Double valueNumeric) {
        this.valueNumeric = valueNumeric;
    }
    
    public LocalDateTime getValueDatetime() {
        return valueDatetime;
    }
    
    public void setValueDatetime(LocalDateTime valueDatetime) {
        this.valueDatetime = valueDatetime;
    }
    
    public Boolean getValueBoolean() {
        return valueBoolean;
    }
    
    public void setValueBoolean(Boolean valueBoolean) {
        this.valueBoolean = valueBoolean;
    }
    
    public Integer getValueCodedId() {
        return valueCodedId;
    }
    
    public void setValueCodedId(Integer valueCodedId) {
        this.valueCodedId = valueCodedId;
    }
    
    public String getValueCodedName() {
        return valueCodedName;
    }
    
    public void setValueCodedName(String valueCodedName) {
        this.valueCodedName = valueCodedName;
    }
    
    public Integer getObsGroupId() {
        return obsGroupId;
    }
    
    public void setObsGroupId(Integer obsGroupId) {
        this.obsGroupId = obsGroupId;
    }
    
    public List<ObsDTO> getGroupMembers() {
        return groupMembers;
    }
    
    public void setGroupMembers(List<ObsDTO> groupMembers) {
        this.groupMembers = groupMembers;
    }
    
    public LocalDateTime getObsDatetime() {
        return obsDatetime;
    }
    
    public void setObsDatetime(LocalDateTime obsDatetime) {
        this.obsDatetime = obsDatetime;
    }
    
    public String getComment() {
        return comment;
    }
    
    public void setComment(String comment) {
        this.comment = comment;
    }
    
    public Integer getCreator() {
        return creator;
    }
    
    public void setCreator(Integer creator) {
        this.creator = creator;
    }
    
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }
    
    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }
    
    public Boolean getVoided() {
        return voided;
    }
    
    public void setVoided(Boolean voided) {
        this.voided = voided;
    }
    
    public Integer getVoidedBy() {
        return voidedBy;
    }
    
    public void setVoidedBy(Integer voidedBy) {
        this.voidedBy = voidedBy;
    }
    
    public LocalDateTime getDateVoided() {
        return dateVoided;
    }
    
    public void setDateVoided(LocalDateTime dateVoided) {
        this.dateVoided = dateVoided;
    }
    
    public String getVoidReason() {
        return voidReason;
    }
    
    public void setVoidReason(String voidReason) {
        this.voidReason = voidReason;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}

package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO pour Form - Formulaire clinique
 */
public class FormDTO {
    
    private Integer formId;
    private String name;
    private String version;
    private String build;
    private Boolean published;
    private String description;
    
    // Relations dénormalisées
    private Integer encounterTypeId;
    private String encounterTypeName;
    
    // Champs du formulaire
    private List<FormFieldDTO> formFields;
    
    // Métadonnées
    private Integer creator;
    private LocalDateTime dateCreated;
    private Integer changedBy;
    private LocalDateTime dateChanged;
    private Boolean retired;
    private LocalDateTime dateRetired;
    private Integer retiredBy;
    private String retireReason;
    private String uuid;
    
    // Constructeurs
    public FormDTO() {}
    
    public FormDTO(Integer formId, String name, String version, Boolean published) {
        this.formId = formId;
        this.name = name;
        this.version = version;
        this.published = published;
    }
    
    // Getters et Setters
    public Integer getFormId() {
        return formId;
    }
    
    public void setFormId(Integer formId) {
        this.formId = formId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getVersion() {
        return version;
    }
    
    public void setVersion(String version) {
        this.version = version;
    }
    
    public String getBuild() {
        return build;
    }
    
    public void setBuild(String build) {
        this.build = build;
    }
    
    public Boolean getPublished() {
        return published;
    }
    
    public void setPublished(Boolean published) {
        this.published = published;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getEncounterTypeId() {
        return encounterTypeId;
    }
    
    public void setEncounterTypeId(Integer encounterTypeId) {
        this.encounterTypeId = encounterTypeId;
    }
    
    public String getEncounterTypeName() {
        return encounterTypeName;
    }
    
    public void setEncounterTypeName(String encounterTypeName) {
        this.encounterTypeName = encounterTypeName;
    }
    
    public List<FormFieldDTO> getFormFields() {
        return formFields;
    }
    
    public void setFormFields(List<FormFieldDTO> formFields) {
        this.formFields = formFields;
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
    
    public Integer getChangedBy() {
        return changedBy;
    }
    
    public void setChangedBy(Integer changedBy) {
        this.changedBy = changedBy;
    }
    
    public LocalDateTime getDateChanged() {
        return dateChanged;
    }
    
    public void setDateChanged(LocalDateTime dateChanged) {
        this.dateChanged = dateChanged;
    }
    
    public Boolean getRetired() {
        return retired;
    }
    
    public void setRetired(Boolean retired) {
        this.retired = retired;
    }
    
    public LocalDateTime getDateRetired() {
        return dateRetired;
    }
    
    public void setDateRetired(LocalDateTime dateRetired) {
        this.dateRetired = dateRetired;
    }
    
    public Integer getRetiredBy() {
        return retiredBy;
    }
    
    public void setRetiredBy(Integer retiredBy) {
        this.retiredBy = retiredBy;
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
}

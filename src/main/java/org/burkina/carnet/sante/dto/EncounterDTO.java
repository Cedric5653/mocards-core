package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO pour Encounter - Rencontre/Consultation médicale
 */
public class EncounterDTO {
    
    private Integer encounterId;
    
    // Relations dénormalisées
    private Integer patientId;
    private String patientName;
    private String patientIdentifier;
    
    private Integer encounterTypeId;
    private String encounterTypeName;
    
    private Integer locationId;
    private String locationName;
    
    private Integer formId;
    private String formName;
    private String formVersion;
    
    // Date de la consultation
    private LocalDateTime encounterDatetime;
    
    // Observations de cette rencontre
    private List<ObsDTO> obs;
    
    // Métadonnées
    private Integer creator;
    private LocalDateTime dateCreated;
    private Integer changedBy;
    private LocalDateTime dateChanged;
    private Boolean voided;
    private Integer voidedBy;
    private LocalDateTime dateVoided;
    private String voidReason;
    private String uuid;
    
    // Constructeurs
    public EncounterDTO() {}
    
    public EncounterDTO(Integer encounterId, Integer patientId, LocalDateTime encounterDatetime) {
        this.encounterId = encounterId;
        this.patientId = patientId;
        this.encounterDatetime = encounterDatetime;
    }
    
    // Getters et Setters
    public Integer getEncounterId() {
        return encounterId;
    }
    
    public void setEncounterId(Integer encounterId) {
        this.encounterId = encounterId;
    }
    
    public Integer getPatientId() {
        return patientId;
    }
    
    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }
    
    public String getPatientName() {
        return patientName;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public String getPatientIdentifier() {
        return patientIdentifier;
    }
    
    public void setPatientIdentifier(String patientIdentifier) {
        this.patientIdentifier = patientIdentifier;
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
    
    public Integer getLocationId() {
        return locationId;
    }
    
    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }
    
    public String getLocationName() {
        return locationName;
    }
    
    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }
    
    public Integer getFormId() {
        return formId;
    }
    
    public void setFormId(Integer formId) {
        this.formId = formId;
    }
    
    public String getFormName() {
        return formName;
    }
    
    public void setFormName(String formName) {
        this.formName = formName;
    }
    
    public String getFormVersion() {
        return formVersion;
    }
    
    public void setFormVersion(String formVersion) {
        this.formVersion = formVersion;
    }
    
    public LocalDateTime getEncounterDatetime() {
        return encounterDatetime;
    }
    
    public void setEncounterDatetime(LocalDateTime encounterDatetime) {
        this.encounterDatetime = encounterDatetime;
    }
    
    public List<ObsDTO> getObs() {
        return obs;
    }
    
    public void setObs(List<ObsDTO> obs) {
        this.obs = obs;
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

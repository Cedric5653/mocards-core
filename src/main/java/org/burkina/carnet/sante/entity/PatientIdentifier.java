package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité PatientIdentifier - Identifiants multiples pour un patient
 * Exemples : Numéro national, numéro mutuelle, numéro hospitalier
 */
@Entity
@Table(name = "patient_identifier", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"identifier", "identifier_type"})
})
public class PatientIdentifier {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_identifier_id")
    private Integer patientIdentifierId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "identifier_type", nullable = false)
    private PatientIdentifierType identifierType;
    
    @Column(name = "identifier", nullable = false, length = 255)
    private String identifier;
    
    @Column(name = "preferred")
    private Boolean preferred = false;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location; // Localisation de préférence
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "voided", nullable = false)
    private Boolean voided = false;
    
    @Column(name = "voided_by")
    private Integer voidedBy;
    
    @Column(name = "date_voided")
    private LocalDateTime dateVoided;
    
    @Column(name = "void_reason", length = 255)
    private String voidReason;
    
    @Column(name = "uuid", nullable = false, length = 38, unique = true)
    private String uuid = UUID.randomUUID().toString();
    
    // Getters and Setters
    public Integer getPatientIdentifierId() { return patientIdentifierId; }
    public void setPatientIdentifierId(Integer patientIdentifierId) { this.patientIdentifierId = patientIdentifierId; }
    
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    
    public PatientIdentifierType getIdentifierType() { return identifierType; }
    public void setIdentifierType(PatientIdentifierType identifierType) { this.identifierType = identifierType; }
    
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public LocalDateTime getDateChanged() { return dateChanged; }
    public void setDateChanged(LocalDateTime dateChanged) { this.dateChanged = dateChanged; }
    
    public Integer getChangedBy() { return changedBy; }
    public void setChangedBy(Integer changedBy) { this.changedBy = changedBy; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public Integer getVoidedBy() { return voidedBy; }
    public void setVoidedBy(Integer voidedBy) { this.voidedBy = voidedBy; }
    
    public LocalDateTime getDateVoided() { return dateVoided; }
    public void setDateVoided(LocalDateTime dateVoided) { this.dateVoided = dateVoided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


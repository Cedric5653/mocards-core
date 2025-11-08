package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité Patient - Patients (hérite conceptuellement de person)
 */
@Entity
@Table(name = "patient")
public class Patient {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id")
    private Integer patientId;
    
    // Relation vers Person
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", insertable = false, updatable = false)
    private Person person;
    
    // Relations bidirectionnelles
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Encounter> encounters = new ArrayList<>();
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Visit> visits = new ArrayList<>();
    
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PatientIdentifier> identifiers = new ArrayList<>();
    
    @Column(name = "patient_identifier", unique = true, length = 50)
    private String patientIdentifier;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "voided")
    private Boolean voided = false;
    
    @Column(name = "voided_by")
    private Integer voidedBy;
    
    @Column(name = "date_voided")
    private LocalDateTime dateVoided;
    
    @Column(name = "void_reason", length = 255)
    private String voidReason;
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Getters and Setters
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public String getPatientIdentifier() { return patientIdentifier; }
    public void setPatientIdentifier(String patientIdentifier) { this.patientIdentifier = patientIdentifier; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public Integer getChangedBy() { return changedBy; }
    public void setChangedBy(Integer changedBy) { this.changedBy = changedBy; }
    
    public LocalDateTime getDateChanged() { return dateChanged; }
    public void setDateChanged(LocalDateTime dateChanged) { this.dateChanged = dateChanged; }
    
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
    
    // Relations
    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
    
    public List<Encounter> getEncounters() { return encounters; }
    public void setEncounters(List<Encounter> encounters) { this.encounters = encounters; }
    
    public List<Visit> getVisits() { return visits; }
    public void setVisits(List<Visit> visits) { this.visits = visits; }
    
    public List<PatientIdentifier> getIdentifiers() { return identifiers; }
    public void setIdentifiers(List<PatientIdentifier> identifiers) { this.identifiers = identifiers; }
    
    public void addIdentifier(PatientIdentifier identifier) {
        identifiers.add(identifier);
        identifier.setPatient(this);
    }
}


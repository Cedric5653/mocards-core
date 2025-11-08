package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité Diagnosis - Diagnostics médicaux
 */
@Entity
@Table(name = "diagnosis")
public class Diagnosis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "diagnosis_id")
    private Integer diagnosisId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_id")
    private Encounter encounter;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "visit_id")
    private Visit visit;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "diagnosis_coded")
    private Concept diagnosisCoded;
    
    @Column(name = "diagnosis_non_coded", length = 255)
    private String diagnosisNonCoded;
    
    @Column(name = "confirmed")
    private Boolean confirmed = false;
    
    @Column(name = "`rank`")
    private Integer rank;
    
    @Column(name = "certainty", length = 50)
    private String certainty;
    
    @Column(name = "primary_diagnosis")
    private Boolean primaryDiagnosis = false;
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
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
    public Integer getDiagnosisId() { return diagnosisId; }
    public void setDiagnosisId(Integer diagnosisId) { this.diagnosisId = diagnosisId; }
    
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    
    public Encounter getEncounter() { return encounter; }
    public void setEncounter(Encounter encounter) { this.encounter = encounter; }
    
    public Visit getVisit() { return visit; }
    public void setVisit(Visit visit) { this.visit = visit; }
    
    public Concept getDiagnosisCoded() { return diagnosisCoded; }
    public void setDiagnosisCoded(Concept diagnosisCoded) { this.diagnosisCoded = diagnosisCoded; }
    
    public String getDiagnosisNonCoded() { return diagnosisNonCoded; }
    public void setDiagnosisNonCoded(String diagnosisNonCoded) { this.diagnosisNonCoded = diagnosisNonCoded; }
    
    public Boolean getConfirmed() { return confirmed; }
    public void setConfirmed(Boolean confirmed) { this.confirmed = confirmed; }
    
    public Integer getRank() { return rank; }
    public void setRank(Integer rank) { this.rank = rank; }
    
    public String getCertainty() { return certainty; }
    public void setCertainty(String certainty) { this.certainty = certainty; }
    
    public Boolean getPrimaryDiagnosis() { return primaryDiagnosis; }
    public void setPrimaryDiagnosis(Boolean primaryDiagnosis) { this.primaryDiagnosis = primaryDiagnosis; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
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


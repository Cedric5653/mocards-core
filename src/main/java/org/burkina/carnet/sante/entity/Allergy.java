package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité Allergy - Allergies des patients
 * Représente une allergie connue d'un patient
 */
@Entity
@Table(name = "allergy")
public class Allergy {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allergy_id")
    private Integer allergyId;
    
    // Relations principales
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_id")
    private Encounter encounter;
    
    // Allergène (concept)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "allergen_concept_id", nullable = false)
    private Concept allergen; // Ex: Pénicilline, Oeufs, etc.
    
    // Sévérité
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "severity_concept_id")
    private Concept severity; // Ex: LÉGER, MODÉRÉ, SÉVÈRE
    
    // Type d'allergène
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "allergen_type_concept_id")
    private Concept allergenType; // DRUG, FOOD, ENVIRONMENTAL, etc.
    
    // Réaction
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reaction_concept_id")
    private Concept reaction; // Ex: Urtiquer, Choc anaphylactique
    
    @Column(name = "reaction_non_coded", length = 255)
    private String reactionNonCoded; // Réaction non codifiée
    
    // Commentaires
    @Column(name = "comments", length = 1024)
    private String comments;
    
    // Dates
    @Column(name = "date_onset")
    private LocalDateTime dateOnset; // Date d'apparition
    
    // Métadonnées
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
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
    
    // Constructors
    public Allergy() {}
    
    public Allergy(Integer allergyId) {
        this.allergyId = allergyId;
    }
    
    // Getters and Setters
    public Integer getAllergyId() { return allergyId; }
    public void setAllergyId(Integer allergyId) { this.allergyId = allergyId; }
    
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    
    public Encounter getEncounter() { return encounter; }
    public void setEncounter(Encounter encounter) { this.encounter = encounter; }
    
    public Concept getAllergen() { return allergen; }
    public void setAllergen(Concept allergen) { this.allergen = allergen; }
    
    public Concept getSeverity() { return severity; }
    public void setSeverity(Concept severity) { this.severity = severity; }
    
    public Concept getAllergenType() { return allergenType; }
    public void setAllergenType(Concept allergenType) { this.allergenType = allergenType; }
    
    public Concept getReaction() { return reaction; }
    public void setReaction(Concept reaction) { this.reaction = reaction; }
    
    public String getReactionNonCoded() { return reactionNonCoded; }
    public void setReactionNonCoded(String reactionNonCoded) { this.reactionNonCoded = reactionNonCoded; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDateTime getDateOnset() { return dateOnset; }
    public void setDateOnset(LocalDateTime dateOnset) { this.dateOnset = dateOnset; }
    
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
    
    // Helper method
    public boolean isActive() {
        return !voided;
    }
}


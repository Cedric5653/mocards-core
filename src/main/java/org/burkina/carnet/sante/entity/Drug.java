package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité Drug - Médicaments
 * Représente un médicament de la pharmacopée
 */
@Entity
@Table(name = "drug")
public class Drug {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "drug_id")
    private Integer drugId;
    
    // Concept principal du médicament
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;
    
    // Propriétés du médicament
    @Column(name = "name", length = 255, unique = true)
    private String name;
    
    @Column(name = "combination")
    private Boolean combination = false; // Médicament combiné
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dosage_form")
    private Concept dosageForm; // Forme : Comprimé, Sirop, etc.
    
    @Column(name = "strength", length = 255)
    private String strength; // Ex: "500mg", "10ml"
    
    @Column(name = "minimum_daily_dose")
    private Double minimumDailyDose;
    
    @Column(name = "maximum_daily_dose")
    private Double maximumDailyDose;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dose_limit_units")
    private Concept doseLimitUnits; // Unités : mg, ml, etc.
    
    @Column(name = "full_name", columnDefinition = "TEXT")
    private String fullName; // Nom complet avec forme et dosage
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Ingrédients (relation OneToMany vers DrugIngredient si nécessaire)
    @Column(name = "ingredients")
    private String ingredients; // Ingrédients principaux (comma-separated)
    
    @Column(name = "manufacturer", length = 255)
    private String manufacturer; // Fabricant
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    @Column(name = "retired")
    private Boolean retired = false;
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    // Constructors
    public Drug() {}
    
    public Drug(Integer drugId) {
        this.drugId = drugId;
    }
    
    // Getters and Setters
    public Integer getDrugId() { return drugId; }
    public void setDrugId(Integer drugId) { this.drugId = drugId; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Boolean getCombination() { return combination; }
    public void setCombination(Boolean combination) { this.combination = combination; }
    
    public Concept getDosageForm() { return dosageForm; }
    public void setDosageForm(Concept dosageForm) { this.dosageForm = dosageForm; }
    
    public String getStrength() { return strength; }
    public void setStrength(String strength) { this.strength = strength; }
    
    public Double getMinimumDailyDose() { return minimumDailyDose; }
    public void setMinimumDailyDose(Double minimumDailyDose) { this.minimumDailyDose = minimumDailyDose; }
    
    public Double getMaximumDailyDose() { return maximumDailyDose; }
    public void setMaximumDailyDose(Double maximumDailyDose) { this.maximumDailyDose = maximumDailyDose; }
    
    public Concept getDoseLimitUnits() { return doseLimitUnits; }
    public void setDoseLimitUnits(Concept doseLimitUnits) { this.doseLimitUnits = doseLimitUnits; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }
    
    public Integer getRetiredBy() { return retiredBy; }
    public void setRetiredBy(Integer retiredBy) { this.retiredBy = retiredBy; }
    
    public LocalDateTime getDateRetired() { return dateRetired; }
    public void setDateRetired(LocalDateTime dateRetired) { this.dateRetired = dateRetired; }
    
    public String getRetireReason() { return retireReason; }
    public void setRetireReason(String retireReason) { this.retireReason = retireReason; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public Integer getChangedBy() { return changedBy; }
    public void setChangedBy(Integer changedBy) { this.changedBy = changedBy; }
    
    public LocalDateTime getDateChanged() { return dateChanged; }
    public void setDateChanged(LocalDateTime dateChanged) { this.dateChanged = dateChanged; }
    
    // Helper methods
    public String getDisplayName() {
        if (fullName != null && !fullName.isEmpty()) {
            return fullName;
        }
        if (name != null && strength != null) {
            return name + " " + strength;
        }
        return name != null ? name : "Drug #" + drugId;
    }
}


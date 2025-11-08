package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Form - Représente un formulaire clinique pour la saisie de données
 * Utilisé dans les encounters pour structurer la collecte d'informations
 */
@Entity
@Table(name = "form")
public class Form {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "form_id")
    private Integer formId;
    
    @Column(name = "name", nullable = false, length = 255)
    private String name;
    
    @Column(name = "version", nullable = false, length = 50)
    private String version;
    
    @Column(name = "build", length = 50)
    private String build;
    
    @Column(name = "published", nullable = false)
    private Boolean published = false;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Relation avec EncounterType
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_type")
    private EncounterType encounterType;
    
    // Champs FormField (relation bidirectionnelle)
    @OneToMany(mappedBy = "form", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("fieldNumber ASC")
    private Set<FormField> formFields = new HashSet<>();
    
    // Métadonnées
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "retired", nullable = false)
    private Boolean retired = false;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "uuid", nullable = false, unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructeurs
    public Form() {}
    
    public Form(String name, String version, String description) {
        this.name = name;
        this.version = version;
        this.description = description;
    }
    
    // Helper methods pour gérer la relation bidirectionnelle
    public void addFormField(FormField formField) {
        if (formFields == null) {
            formFields = new HashSet<>();
        }
        formFields.add(formField);
        formField.setForm(this);
    }
    
    public void removeFormField(FormField formField) {
        if (formFields != null) {
            formFields.remove(formField);
            formField.setForm(null);
        }
    }
    
    /**
     * Retourne les champs ordonnés par fieldNumber
     */
    public List<FormField> getOrderedFormFields() {
        if (formFields == null) {
            return new ArrayList<>();
        }
        List<FormField> ordered = new ArrayList<>(formFields);
        ordered.sort(Comparator.comparingInt(ff -> 
            ff.getFieldNumber() != null ? ff.getFieldNumber() : Integer.MAX_VALUE
        ));
        return ordered;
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
    
    public EncounterType getEncounterType() {
        return encounterType;
    }
    
    public void setEncounterType(EncounterType encounterType) {
        this.encounterType = encounterType;
    }
    
    public Set<FormField> getFormFields() {
        return formFields;
    }
    
    public void setFormFields(Set<FormField> formFields) {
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
    
    @Override
    public String toString() {
        return "Form{" +
                "formId=" + formId +
                ", name='" + name + '\'' +
                ", version='" + version + '\'' +
                ", published=" + published +
                '}';
    }
}

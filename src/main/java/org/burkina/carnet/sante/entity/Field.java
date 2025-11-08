package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Field - Représente un champ de formulaire (widget/input)
 * Peut être réutilisé dans plusieurs formulaires via FormField
 */
@Entity
@Table(name = "field")
public class Field {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "field_id")
    private Integer fieldId;
    
    @Column(name = "name", nullable = false, length = 255)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Type de champ (TEXT, NUMERIC, CODED, DATE, etc.)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "field_type")
    private FieldType fieldType;
    
    // Concept associé (pour les champs CODED)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id")
    private Concept concept;
    
    // Table/Attribut pour champs custom
    @Column(name = "table_name", length = 50)
    private String tableName;
    
    @Column(name = "attribute_name", length = 50)
    private String attributeName;
    
    @Column(name = "default_value", columnDefinition = "TEXT")
    private String defaultValue;
    
    @Column(name = "select_multiple")
    private Boolean selectMultiple = false;
    
    // Réponses possibles pour les champs CODED
    @OneToMany(mappedBy = "field", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<FieldAnswer> answers = new HashSet<>();
    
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
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "uuid", nullable = false, unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructeurs
    public Field() {}
    
    public Field(String name, FieldType fieldType) {
        this.name = name;
        this.fieldType = fieldType;
    }
    
    // Helper methods
    public void addAnswer(FieldAnswer answer) {
        if (answers == null) {
            answers = new HashSet<>();
        }
        answers.add(answer);
        answer.setField(this);
    }
    
    public void removeAnswer(FieldAnswer answer) {
        if (answers != null) {
            answers.remove(answer);
            answer.setField(null);
        }
    }
    
    // Getters et Setters
    public Integer getFieldId() {
        return fieldId;
    }
    
    public void setFieldId(Integer fieldId) {
        this.fieldId = fieldId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public FieldType getFieldType() {
        return fieldType;
    }
    
    public void setFieldType(FieldType fieldType) {
        this.fieldType = fieldType;
    }
    
    public Concept getConcept() {
        return concept;
    }
    
    public void setConcept(Concept concept) {
        this.concept = concept;
    }
    
    public String getTableName() {
        return tableName;
    }
    
    public void setTableName(String tableName) {
        this.tableName = tableName;
    }
    
    public String getAttributeName() {
        return attributeName;
    }
    
    public void setAttributeName(String attributeName) {
        this.attributeName = attributeName;
    }
    
    public String getDefaultValue() {
        return defaultValue;
    }
    
    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    public Boolean getSelectMultiple() {
        return selectMultiple;
    }
    
    public void setSelectMultiple(Boolean selectMultiple) {
        this.selectMultiple = selectMultiple;
    }
    
    public Set<FieldAnswer> getAnswers() {
        return answers;
    }
    
    public void setAnswers(Set<FieldAnswer> answers) {
        this.answers = answers;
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
    
    public Integer getRetiredBy() {
        return retiredBy;
    }
    
    public void setRetiredBy(Integer retiredBy) {
        this.retiredBy = retiredBy;
    }
    
    public LocalDateTime getDateRetired() {
        return dateRetired;
    }
    
    public void setDateRetired(LocalDateTime dateRetired) {
        this.dateRetired = dateRetired;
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
        return "Field{" +
                "fieldId=" + fieldId +
                ", name='" + name + '\'' +
                ", fieldType=" + (fieldType != null ? fieldType.getName() : "null") +
                '}';
    }
}

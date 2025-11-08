package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * FormField - Lie un Field à un Form avec métadonnées spécifiques
 * (position, page, requis, min/max occurrences, etc.)
 */
@Entity
@Table(name = "form_field")
public class FormField {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "form_field_id")
    private Integer formFieldId;
    
    // Relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "form_id", nullable = false)
    private Form form;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "field_id", nullable = false)
    private Field field;
    
    // Parent FormField pour groupes/sections
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_form_field")
    private FormField parent;
    
    // Position et organisation
    @Column(name = "field_number")
    private Integer fieldNumber;
    
    @Column(name = "field_part", length = 5)
    private String fieldPart;
    
    @Column(name = "page_number")
    private Integer pageNumber;
    
    // Contraintes
    @Column(name = "min_occurs")
    private Integer minOccurs = 0;
    
    @Column(name = "max_occurs")
    private Integer maxOccurs = 1; // -1 pour illimité
    
    @Column(name = "required", nullable = false)
    private Boolean required = false;
    
    @Column(name = "sort_weight")
    private Double sortWeight;
    
    // Métadonnées
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "uuid", nullable = false, unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructeurs
    public FormField() {}
    
    public FormField(Form form, Field field, Integer fieldNumber) {
        this.form = form;
        this.field = field;
        this.fieldNumber = fieldNumber;
    }
    
    // Getters et Setters
    public Integer getFormFieldId() {
        return formFieldId;
    }
    
    public void setFormFieldId(Integer formFieldId) {
        this.formFieldId = formFieldId;
    }
    
    public Form getForm() {
        return form;
    }
    
    public void setForm(Form form) {
        this.form = form;
    }
    
    public Field getField() {
        return field;
    }
    
    public void setField(Field field) {
        this.field = field;
    }
    
    public FormField getParent() {
        return parent;
    }
    
    public void setParent(FormField parent) {
        this.parent = parent;
    }
    
    public Integer getFieldNumber() {
        return fieldNumber;
    }
    
    public void setFieldNumber(Integer fieldNumber) {
        this.fieldNumber = fieldNumber;
    }
    
    public String getFieldPart() {
        return fieldPart;
    }
    
    public void setFieldPart(String fieldPart) {
        this.fieldPart = fieldPart;
    }
    
    public Integer getPageNumber() {
        return pageNumber;
    }
    
    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }
    
    public Integer getMinOccurs() {
        return minOccurs;
    }
    
    public void setMinOccurs(Integer minOccurs) {
        this.minOccurs = minOccurs;
    }
    
    public Integer getMaxOccurs() {
        return maxOccurs;
    }
    
    public void setMaxOccurs(Integer maxOccurs) {
        this.maxOccurs = maxOccurs;
    }
    
    public Boolean getRequired() {
        return required;
    }
    
    public void setRequired(Boolean required) {
        this.required = required;
    }
    
    public Double getSortWeight() {
        return sortWeight;
    }
    
    public void setSortWeight(Double sortWeight) {
        this.sortWeight = sortWeight;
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
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public String toString() {
        return "FormField{" +
                "formFieldId=" + formFieldId +
                ", fieldNumber=" + fieldNumber +
                ", required=" + required +
                '}';
    }
}

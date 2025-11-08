package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * FieldType - Type de champ de formulaire MOCARD
 * Ex: TEXT, NUMERIC, CODED, DATE, CONCEPT, DATABASE, etc.
 */
@Entity
@Table(name = "field_type")
public class FieldType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "field_type_id")
    private Integer fieldTypeId;
    
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "is_set", nullable = false)
    private Boolean isSet = false;
    
    // Constructeurs
    public FieldType() {}
    
    public FieldType(String name, String description, Boolean isSet) {
        this.name = name;
        this.description = description;
        this.isSet = isSet;
    }
    
    // Getters et Setters
    public Integer getFieldTypeId() {
        return fieldTypeId;
    }
    
    public void setFieldTypeId(Integer fieldTypeId) {
        this.fieldTypeId = fieldTypeId;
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
    
    public Boolean getIsSet() {
        return isSet;
    }
    
    public void setIsSet(Boolean isSet) {
        this.isSet = isSet;
    }
    
    @Override
    public String toString() {
        return "FieldType{" +
                "fieldTypeId=" + fieldTypeId +
                ", name='" + name + '\'' +
                ", isSet=" + isSet +
                '}';
    }
}

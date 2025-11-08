package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * Entité PersonAttributeType - Types d'attributs personnalisables pour les personnes MOCARD
 * Exemples : phone_number, email, occupation, blood_group, etc.
 */
@Entity
@Table(name = "person_attribute_type")
public class PersonAttributeType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_attribute_type_id")
    private Integer personAttributeTypeId;
    
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "format", length = 50)
    private String format; // TEXT, NUMBER, DATE, BOOLEAN, CUSTOM
    
    @Column(name = "foreign_key")
    private Integer foreignKey;
    
    @Column(name = "searchable", nullable = false)
    private Boolean searchable = false;
    
    @Column(name = "edit_privilege", length = 255)
    private String editPrivilege; // Privilège requis pour éditer cet attribut
    
    @Column(name = "view_privilege", length = 255)
    private String viewPrivilege; // Privilège requis pour voir cet attribut
    
    // Getters and Setters
    public Integer getPersonAttributeTypeId() { return personAttributeTypeId; }
    public void setPersonAttributeTypeId(Integer personAttributeTypeId) { this.personAttributeTypeId = personAttributeTypeId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    
    public Integer getForeignKey() { return foreignKey; }
    public void setForeignKey(Integer foreignKey) { this.foreignKey = foreignKey; }
    
    public Boolean getSearchable() { return searchable; }
    public void setSearchable(Boolean searchable) { this.searchable = searchable; }
    
    public String getEditPrivilege() { return editPrivilege; }
    public void setEditPrivilege(String editPrivilege) { this.editPrivilege = editPrivilege; }
    
    public String getViewPrivilege() { return viewPrivilege; }
    public void setViewPrivilege(String viewPrivilege) { this.viewPrivilege = viewPrivilege; }
}


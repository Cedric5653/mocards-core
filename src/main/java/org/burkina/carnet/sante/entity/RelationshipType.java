package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * Entité RelationshipType - Types de relations entre personnes MOCARD
 * Exemples : Parent, Enfant, Conjoint, Frère, Sœur, etc.
 */
@Entity
@Table(name = "relationship_type")
public class RelationshipType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "relationship_type_id")
    private Integer relationshipTypeId;
    
    @Column(name = "a_is_to_b", nullable = false, length = 50)
    private String aIsToB; // Exemple : "Parent"
    
    @Column(name = "b_is_to_a", nullable = false, length = 50)
    private String bIsToA; // Exemple : "Enfant"
    
    @Column(name = "preferred", nullable = false)
    private Boolean preferred = false;
    
    @Column(name = "weight")
    private Integer weight;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Getters and Setters
    public Integer getRelationshipTypeId() { return relationshipTypeId; }
    public void setRelationshipTypeId(Integer relationshipTypeId) { this.relationshipTypeId = relationshipTypeId; }
    
    public String getAIsToB() { return aIsToB; }
    public void setAIsToB(String aIsToB) { this.aIsToB = aIsToB; }
    
    public String getBIsToA() { return bIsToA; }
    public void setBIsToA(String bIsToA) { this.bIsToA = bIsToA; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public Integer getWeight() { return weight; }
    public void setWeight(Integer weight) { this.weight = weight; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}


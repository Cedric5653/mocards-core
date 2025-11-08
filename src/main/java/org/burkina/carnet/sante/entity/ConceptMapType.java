package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * ConceptMapType - Type de mapping entre concepts MOCARD
 * Définit la relation sémantique entre deux concepts
 * Exemples : SAME-AS, NARROWER-THAN, BROADER-THAN, etc.
 */
@Entity
@Table(name = "concept_map_type")
public class ConceptMapType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_map_type_id")
    private Integer conceptMapTypeId;
    
    /**
     * Nom du type de mapping (ex: "SAME-AS", "NARROWER-THAN")
     */
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    /**
     * Description du type de mapping
     */
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    /**
     * Indique si c'est un mapping "hidden" (non visible aux utilisateurs)
     */
    @Column(name = "is_hidden", nullable = false)
    private Boolean isHidden = false;
    
    // Constructeurs
    public ConceptMapType() {}
    
    public ConceptMapType(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    // Getters et Setters
    public Integer getConceptMapTypeId() {
        return conceptMapTypeId;
    }
    
    public void setConceptMapTypeId(Integer conceptMapTypeId) {
        this.conceptMapTypeId = conceptMapTypeId;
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
    
    public Boolean getIsHidden() {
        return isHidden;
    }
    
    public void setIsHidden(Boolean isHidden) {
        this.isHidden = isHidden;
    }
    
    @Override
    public String toString() {
        return "ConceptMapType{" +
                "conceptMapTypeId=" + conceptMapTypeId +
                ", name='" + name + '\'' +
                ", isHidden=" + isHidden +
                '}';
    }
}

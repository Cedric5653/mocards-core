package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * Entité ConceptClass - Classes de concepts MOCARD
 * Question, Finding, Test, Drug, Procedure, etc.
 */
@Entity
@Table(name = "concept_class")
public class ConceptClass extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_class_id")
    private Integer conceptClassId;
    
    @Column(name = "name", unique = true, length = 255)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    // Constructors
    public ConceptClass() {}
    
    public ConceptClass(Integer conceptClassId) {
        this.conceptClassId = conceptClassId;
    }
    
    public ConceptClass(String name) {
        this.name = name;
    }
    
    // Getters and Setters
    public Integer getConceptClassId() { return conceptClassId; }
    public void setConceptClassId(Integer conceptClassId) { this.conceptClassId = conceptClassId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

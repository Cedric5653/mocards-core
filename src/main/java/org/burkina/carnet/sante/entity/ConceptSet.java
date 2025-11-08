package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité ConceptSet - Représente un concept dans un set de concepts
 */
@Entity
@Table(name = "concept_set")
public class ConceptSet {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_set_id")
    private Integer conceptSetId;
    
    // Le concept qui est dans le set
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id")
    private Concept concept;
    
    // Le concept set parent
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_set")
    private Concept conceptSet;
    
    @Column(name = "sort_weight")
    private Double sortWeight;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructors
    public ConceptSet() {}
    
    public ConceptSet(Concept concept, Concept conceptSet) {
        this.concept = concept;
        this.conceptSet = conceptSet;
    }
    
    // Getters and Setters
    public Integer getConceptSetId() { return conceptSetId; }
    public void setConceptSetId(Integer conceptSetId) { this.conceptSetId = conceptSetId; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public Concept getConceptSet() { return conceptSet; }
    public void setConceptSet(Concept conceptSet) { this.conceptSet = conceptSet; }
    
    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


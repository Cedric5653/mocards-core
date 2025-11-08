package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité ConceptAnswer - Réponses possibles pour un concept de type CODED
 */
@Entity
@Table(name = "concept_answer")
public class ConceptAnswer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_answer_id")
    private Integer conceptAnswerId;
    
    // Le concept qui pose la question
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;
    
    // Le concept qui est la réponse
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "answer_concept", nullable = false)
    private Concept answerConcept;
    
    // Poids de tri (pour ordre d'affichage)
    @Column(name = "sort_weight")
    private Double sortWeight;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructors
    public ConceptAnswer() {}
    
    public ConceptAnswer(Concept concept, Concept answerConcept) {
        this.concept = concept;
        this.answerConcept = answerConcept;
    }
    
    // Getters and Setters
    public Integer getConceptAnswerId() { return conceptAnswerId; }
    public void setConceptAnswerId(Integer conceptAnswerId) { this.conceptAnswerId = conceptAnswerId; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public Concept getAnswerConcept() { return answerConcept; }
    public void setAnswerConcept(Concept answerConcept) { this.answerConcept = answerConcept; }
    
    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


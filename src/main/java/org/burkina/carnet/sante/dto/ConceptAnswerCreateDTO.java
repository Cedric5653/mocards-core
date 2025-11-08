package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

/**
 * DTO pour ajouter une réponse à un concept
 */
public class ConceptAnswerCreateDTO {
    
    @NotNull(message = "Le answerConceptId est obligatoire")
    private Integer answerConceptId;
    
    private Double sortWeight;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Getters and Setters
    public Integer getAnswerConceptId() { return answerConceptId; }
    public void setAnswerConceptId(Integer answerConceptId) { this.answerConceptId = answerConceptId; }
    
    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


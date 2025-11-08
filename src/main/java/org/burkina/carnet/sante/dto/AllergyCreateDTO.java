package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTO pour la création d'une allergie
 */
public class AllergyCreateDTO {
    
    @NotNull(message = "Le patientId est obligatoire")
    private Integer patientId;
    
    @NotNull(message = "L'allergenConceptId est obligatoire")
    private Integer allergenConceptId;
    
    private Integer encounterId;
    
    private Integer severityConceptId; // LÉGER, MODÉRÉ, SÉVÈRE
    
    private Integer allergenTypeConceptId; // DRUG, FOOD, ENVIRONMENTAL
    
    private Integer reactionConceptId; // Type de réaction
    
    private String reactionNonCoded;
    
    private String comments;
    
    private LocalDateTime dateOnset;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public AllergyCreateDTO() {}
    
    // Getters and Setters
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public Integer getAllergenConceptId() { return allergenConceptId; }
    public void setAllergenConceptId(Integer allergenConceptId) { this.allergenConceptId = allergenConceptId; }
    
    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }
    
    public Integer getSeverityConceptId() { return severityConceptId; }
    public void setSeverityConceptId(Integer severityConceptId) { this.severityConceptId = severityConceptId; }
    
    public Integer getAllergenTypeConceptId() { return allergenTypeConceptId; }
    public void setAllergenTypeConceptId(Integer allergenTypeConceptId) { this.allergenTypeConceptId = allergenTypeConceptId; }
    
    public Integer getReactionConceptId() { return reactionConceptId; }
    public void setReactionConceptId(Integer reactionConceptId) { this.reactionConceptId = reactionConceptId; }
    
    public String getReactionNonCoded() { return reactionNonCoded; }
    public void setReactionNonCoded(String reactionNonCoded) { this.reactionNonCoded = reactionNonCoded; }
    
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    
    public LocalDateTime getDateOnset() { return dateOnset; }
    public void setDateOnset(LocalDateTime dateOnset) { this.dateOnset = dateOnset; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


package org.burkina.carnet.sante.dto;

/**
 * DTO pour FieldAnswer - Réponse possible d'un champ CODED
 */
public class FieldAnswerDTO {
    
    private Integer fieldAnswerId;
    private Integer fieldId;
    
    // Concept answer dénormalisé
    private Integer answerId;
    private String answerName;
    private String answerUuid;
    
    private String uuid;
    
    // Constructeurs
    public FieldAnswerDTO() {}
    
    public FieldAnswerDTO(Integer fieldAnswerId, Integer answerId, String answerName) {
        this.fieldAnswerId = fieldAnswerId;
        this.answerId = answerId;
        this.answerName = answerName;
    }
    
    // Getters et Setters
    public Integer getFieldAnswerId() {
        return fieldAnswerId;
    }
    
    public void setFieldAnswerId(Integer fieldAnswerId) {
        this.fieldAnswerId = fieldAnswerId;
    }
    
    public Integer getFieldId() {
        return fieldId;
    }
    
    public void setFieldId(Integer fieldId) {
        this.fieldId = fieldId;
    }
    
    public Integer getAnswerId() {
        return answerId;
    }
    
    public void setAnswerId(Integer answerId) {
        this.answerId = answerId;
    }
    
    public String getAnswerName() {
        return answerName;
    }
    
    public void setAnswerName(String answerName) {
        this.answerName = answerName;
    }
    
    public String getAnswerUuid() {
        return answerUuid;
    }
    
    public void setAnswerUuid(String answerUuid) {
        this.answerUuid = answerUuid;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}

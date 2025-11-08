package org.burkina.carnet.sante.dto;

import java.util.List;

/**
 * DTO pour Field - Champ réutilisable
 */
public class FieldDTO {
    
    private Integer fieldId;
    private String name;
    private String description;
    private String defaultValue;
    private Boolean selectMultiple;
    
    // Type de champ dénormalisé
    private Integer fieldTypeId;
    private String fieldTypeName;
    private Boolean isSet;
    
    // Concept dénormalisé
    private Integer conceptId;
    private String conceptName;
    
    // Table de base de données (pour type DATABASE)
    private String tableName;
    private String attributeName;
    
    // Réponses possibles (pour type CODED)
    private List<FieldAnswerDTO> answers;
    
    // Métadonnées
    private Boolean retired;
    private String retireReason;
    private String uuid;
    
    // Constructeurs
    public FieldDTO() {}
    
    public FieldDTO(Integer fieldId, String name, String fieldTypeName) {
        this.fieldId = fieldId;
        this.name = name;
        this.fieldTypeName = fieldTypeName;
    }
    
    // Getters et Setters
    public Integer getFieldId() {
        return fieldId;
    }
    
    public void setFieldId(Integer fieldId) {
        this.fieldId = fieldId;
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
    
    public String getDefaultValue() {
        return defaultValue;
    }
    
    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    public Boolean getSelectMultiple() {
        return selectMultiple;
    }
    
    public void setSelectMultiple(Boolean selectMultiple) {
        this.selectMultiple = selectMultiple;
    }
    
    public Integer getFieldTypeId() {
        return fieldTypeId;
    }
    
    public void setFieldTypeId(Integer fieldTypeId) {
        this.fieldTypeId = fieldTypeId;
    }
    
    public String getFieldTypeName() {
        return fieldTypeName;
    }
    
    public void setFieldTypeName(String fieldTypeName) {
        this.fieldTypeName = fieldTypeName;
    }
    
    public Boolean getIsSet() {
        return isSet;
    }
    
    public void setIsSet(Boolean isSet) {
        this.isSet = isSet;
    }
    
    public Integer getConceptId() {
        return conceptId;
    }
    
    public void setConceptId(Integer conceptId) {
        this.conceptId = conceptId;
    }
    
    public String getConceptName() {
        return conceptName;
    }
    
    public void setConceptName(String conceptName) {
        this.conceptName = conceptName;
    }
    
    public String getTableName() {
        return tableName;
    }
    
    public void setTableName(String tableName) {
        this.tableName = tableName;
    }
    
    public String getAttributeName() {
        return attributeName;
    }
    
    public void setAttributeName(String attributeName) {
        this.attributeName = attributeName;
    }
    
    public List<FieldAnswerDTO> getAnswers() {
        return answers;
    }
    
    public void setAnswers(List<FieldAnswerDTO> answers) {
        this.answers = answers;
    }
    
    public Boolean getRetired() {
        return retired;
    }
    
    public void setRetired(Boolean retired) {
        this.retired = retired;
    }
    
    public String getRetireReason() {
        return retireReason;
    }
    
    public void setRetireReason(String retireReason) {
        this.retireReason = retireReason;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}

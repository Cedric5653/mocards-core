package org.burkina.carnet.sante.dto;

/**
 * DTO pour FormField - Champ de formulaire avec ses métadonnées de placement
 */
public class FormFieldDTO {
    
    private Integer formFieldId;
    private Integer formId;
    private Integer fieldId;
    
    // Informations dénormalisées du Field
    private String fieldName;
    private String fieldDescription;
    private String fieldTypeName;
    private Boolean selectMultiple;
    
    // Informations dénormalisées du Concept
    private Integer conceptId;
    private String conceptName;
    
    // Métadonnées de placement
    private Integer parentId;
    private String parentName;
    private Integer fieldNumber;
    private String fieldPart;
    private Integer pageNumber;
    private Integer minOccurs;
    private Integer maxOccurs;
    private Boolean required;
    private Double sortWeight;
    
    // Constructeurs
    public FormFieldDTO() {}
    
    public FormFieldDTO(Integer formFieldId, String fieldName, Integer fieldNumber, Boolean required) {
        this.formFieldId = formFieldId;
        this.fieldName = fieldName;
        this.fieldNumber = fieldNumber;
        this.required = required;
    }
    
    // Getters et Setters
    public Integer getFormFieldId() {
        return formFieldId;
    }
    
    public void setFormFieldId(Integer formFieldId) {
        this.formFieldId = formFieldId;
    }
    
    public Integer getFormId() {
        return formId;
    }
    
    public void setFormId(Integer formId) {
        this.formId = formId;
    }
    
    public Integer getFieldId() {
        return fieldId;
    }
    
    public void setFieldId(Integer fieldId) {
        this.fieldId = fieldId;
    }
    
    public String getFieldName() {
        return fieldName;
    }
    
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }
    
    public String getFieldDescription() {
        return fieldDescription;
    }
    
    public void setFieldDescription(String fieldDescription) {
        this.fieldDescription = fieldDescription;
    }
    
    public String getFieldTypeName() {
        return fieldTypeName;
    }
    
    public void setFieldTypeName(String fieldTypeName) {
        this.fieldTypeName = fieldTypeName;
    }
    
    public Boolean getSelectMultiple() {
        return selectMultiple;
    }
    
    public void setSelectMultiple(Boolean selectMultiple) {
        this.selectMultiple = selectMultiple;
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
    
    public Integer getParentId() {
        return parentId;
    }
    
    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }
    
    public String getParentName() {
        return parentName;
    }
    
    public void setParentName(String parentName) {
        this.parentName = parentName;
    }
    
    public Integer getFieldNumber() {
        return fieldNumber;
    }
    
    public void setFieldNumber(Integer fieldNumber) {
        this.fieldNumber = fieldNumber;
    }
    
    public String getFieldPart() {
        return fieldPart;
    }
    
    public void setFieldPart(String fieldPart) {
        this.fieldPart = fieldPart;
    }
    
    public Integer getPageNumber() {
        return pageNumber;
    }
    
    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }
    
    public Integer getMinOccurs() {
        return minOccurs;
    }
    
    public void setMinOccurs(Integer minOccurs) {
        this.minOccurs = minOccurs;
    }
    
    public Integer getMaxOccurs() {
        return maxOccurs;
    }
    
    public void setMaxOccurs(Integer maxOccurs) {
        this.maxOccurs = maxOccurs;
    }
    
    public Boolean getRequired() {
        return required;
    }
    
    public void setRequired(Boolean required) {
        this.required = required;
    }
    
    public Double getSortWeight() {
        return sortWeight;
    }
    
    public void setSortWeight(Double sortWeight) {
        this.sortWeight = sortWeight;
    }
}

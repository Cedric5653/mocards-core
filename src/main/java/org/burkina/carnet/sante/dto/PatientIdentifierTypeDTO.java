package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatientIdentifierTypeDTO {
    
    private Integer patientIdentifierTypeId;
    
    @NotBlank
    @Size(max = 50)
    private String name;
    
    @Size(max = 1000)
    private String description;
    
    @Size(max = 255)
    private String format;
    
    private Boolean checkDigit = false;
    
    @Size(max = 255)
    private String validator;
    
    private Boolean required = false;
    
    private Boolean retired = false;
    
    // Getters and Setters
    public Integer getPatientIdentifierTypeId() { return patientIdentifierTypeId; }
    public void setPatientIdentifierTypeId(Integer patientIdentifierTypeId) { this.patientIdentifierTypeId = patientIdentifierTypeId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    
    public Boolean getCheckDigit() { return checkDigit; }
    public void setCheckDigit(Boolean checkDigit) { this.checkDigit = checkDigit; }
    
    public String getValidator() { return validator; }
    public void setValidator(String validator) { this.validator = validator; }
    
    public Boolean getRequired() { return required; }
    public void setRequired(Boolean required) { this.required = required; }
    
    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }
}


package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO pour la création d'un patient
 */
public class PatientCreateDTO {
    
    @NotBlank(message = "Le patientIdentifier est obligatoire")
    @Size(min = 3, max = 50, message = "Le patientIdentifier doit contenir entre 3 et 50 caractères")
    private String patientIdentifier;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public PatientCreateDTO() {}
    
    public PatientCreateDTO(String patientIdentifier, Integer creator) {
        this.patientIdentifier = patientIdentifier;
        this.creator = creator;
    }
    
    // Getters and Setters
    public String getPatientIdentifier() {
        return patientIdentifier;
    }
    
    public void setPatientIdentifier(String patientIdentifier) {
        this.patientIdentifier = patientIdentifier;
    }
    
    public Integer getCreator() {
        return creator;
    }
    
    public void setCreator(Integer creator) {
        this.creator = creator;
    }
}


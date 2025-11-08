package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * Entité PatientIdentifierType - Types d'identifiants pour les patients MOCARD
 * Exemples : Numéro National, Numéro Mutuelle, Numéro Hospitalier, etc.
 */
@Entity
@Table(name = "patient_identifier_type")
public class PatientIdentifierType extends BaseMocardMetadata {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_identifier_type_id")
    private Integer patientIdentifierTypeId;
    
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "format", length = 255)
    private String format; // Regex pattern pour validation
    
    @Column(name = "check_digit")
    private Boolean checkDigit = false;
    
    @Column(name = "validator", length = 255)
    private String validator; // Classe de validation custom
    
    @Column(name = "required")
    private Boolean required = false;
    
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
}


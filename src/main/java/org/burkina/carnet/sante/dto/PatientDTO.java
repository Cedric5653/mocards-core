package org.burkina.carnet.sante.dto;

import org.burkina.carnet.sante.entity.Patient;

/**
 * DTO pour les patients
 */
public class PatientDTO {
    
    private Integer patientId;
    private String patientIdentifier;
    private String uuid;
    
    public PatientDTO() {}
    
    public PatientDTO(Patient patient) {
        this.patientId = patient.getPatientId();
        this.patientIdentifier = patient.getPatientIdentifier();
        this.uuid = patient.getUuid();
    }
    
    // Getters and Setters
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public String getPatientIdentifier() { return patientIdentifier; }
    public void setPatientIdentifier(String patientIdentifier) { this.patientIdentifier = patientIdentifier; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


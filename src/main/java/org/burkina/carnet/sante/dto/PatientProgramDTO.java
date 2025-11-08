package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class PatientProgramDTO {
    private Integer patientProgramId;
    private Integer patientId;
    private Integer programId;
    private Integer locationId;
    private LocalDateTime dateEnrolled;
    private LocalDateTime dateCompleted;
    private Integer outcomeConceptId;
    private Boolean voided;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public PatientProgramDTO() {}

    // Getters and Setters
    public Integer getPatientProgramId() { return patientProgramId; }
    public void setPatientProgramId(Integer patientProgramId) { this.patientProgramId = patientProgramId; }

    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }

    public Integer getProgramId() { return programId; }
    public void setProgramId(Integer programId) { this.programId = programId; }

    public Integer getLocationId() { return locationId; }
    public void setLocationId(Integer locationId) { this.locationId = locationId; }

    public LocalDateTime getDateEnrolled() { return dateEnrolled; }
    public void setDateEnrolled(LocalDateTime dateEnrolled) { this.dateEnrolled = dateEnrolled; }

    public LocalDateTime getDateCompleted() { return dateCompleted; }
    public void setDateCompleted(LocalDateTime dateCompleted) { this.dateCompleted = dateCompleted; }

    public Integer getOutcomeConceptId() { return outcomeConceptId; }
    public void setOutcomeConceptId(Integer outcomeConceptId) { this.outcomeConceptId = outcomeConceptId; }

    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


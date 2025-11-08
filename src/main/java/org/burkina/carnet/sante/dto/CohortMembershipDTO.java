package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class CohortMembershipDTO {
    private Integer cohortMembershipId;
    private Integer cohortId;
    private Integer patientId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Boolean voided;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public CohortMembershipDTO() {}

    // Getters and Setters
    public Integer getCohortMembershipId() { return cohortMembershipId; }
    public void setCohortMembershipId(Integer cohortMembershipId) { this.cohortMembershipId = cohortMembershipId; }

    public Integer getCohortId() { return cohortId; }
    public void setCohortId(Integer cohortId) { this.cohortId = cohortId; }

    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }

    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }

    public LocalDateTime getEndDate() { return endDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }

    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


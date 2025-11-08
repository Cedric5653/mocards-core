package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class CohortDTO {
    private Integer cohortId;
    private String name;
    private String description;
    private Boolean voided;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public CohortDTO() {}

    // Getters and Setters
    public Integer getCohortId() { return cohortId; }
    public void setCohortId(Integer cohortId) { this.cohortId = cohortId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


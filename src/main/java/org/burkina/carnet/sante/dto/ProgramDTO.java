package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class ProgramDTO {
    private Integer programId;
    private String name;
    private String description;
    private Integer conceptId;
    private Integer outcomesConceptId;
    private Boolean retired;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public ProgramDTO() {}

    // Getters and Setters
    public Integer getProgramId() { return programId; }
    public void setProgramId(Integer programId) { this.programId = programId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }

    public Integer getOutcomesConceptId() { return outcomesConceptId; }
    public void setOutcomesConceptId(Integer outcomesConceptId) { this.outcomesConceptId = outcomesConceptId; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


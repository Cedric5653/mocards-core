package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class EncounterRoleDTO {
    private Integer encounterRoleId;
    private String name;
    private String description;
    private String uuid;
    private Integer creator;
    private LocalDateTime dateCreated;
    private boolean retired;
    private String retireReason;

    // Constructors
    public EncounterRoleDTO() {}

    public EncounterRoleDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public Integer getEncounterRoleId() { return encounterRoleId; }
    public void setEncounterRoleId(Integer encounterRoleId) { this.encounterRoleId = encounterRoleId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public boolean isRetired() { return retired; }
    public void setRetired(boolean retired) { this.retired = retired; }

    public String getRetireReason() { return retireReason; }
    public void setRetireReason(String retireReason) { this.retireReason = retireReason; }
}


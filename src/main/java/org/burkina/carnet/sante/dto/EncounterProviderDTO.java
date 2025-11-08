package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class EncounterProviderDTO {
    private Integer encounterProviderId;
    private Integer encounterId;
    private Integer providerId;
    private Integer encounterRoleId;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public EncounterProviderDTO() {}

    public EncounterProviderDTO(Integer encounterId, Integer providerId, Integer encounterRoleId) {
        this.encounterId = encounterId;
        this.providerId = providerId;
        this.encounterRoleId = encounterRoleId;
    }

    // Getters and Setters
    public Integer getEncounterProviderId() { return encounterProviderId; }
    public void setEncounterProviderId(Integer encounterProviderId) { this.encounterProviderId = encounterProviderId; }

    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }

    public Integer getProviderId() { return providerId; }
    public void setProviderId(Integer providerId) { this.providerId = providerId; }

    public Integer getEncounterRoleId() { return encounterRoleId; }
    public void setEncounterRoleId(Integer encounterRoleId) { this.encounterRoleId = encounterRoleId; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


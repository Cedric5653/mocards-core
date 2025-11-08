package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class VisitTypeDTO {
    private Integer visitTypeId;
    private String name;
    private String description;
    private String uuid;
    private Integer creator;
    private LocalDateTime dateCreated;
    private boolean retired;
    private String retireReason;

    // Constructors
    public VisitTypeDTO() {}

    public VisitTypeDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public Integer getVisitTypeId() { return visitTypeId; }
    public void setVisitTypeId(Integer visitTypeId) { this.visitTypeId = visitTypeId; }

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


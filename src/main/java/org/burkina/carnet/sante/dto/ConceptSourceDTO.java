package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class ConceptSourceDTO {
    private Integer conceptSourceId;
    private String name;
    private String description;
    private String hl7Code;
    private String uniqueId;
    private Boolean retired;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public ConceptSourceDTO() {}

    public ConceptSourceDTO(String name, String description, String hl7Code) {
        this.name = name;
        this.description = description;
        this.hl7Code = hl7Code;
    }

    // Getters and Setters
    public Integer getConceptSourceId() { return conceptSourceId; }
    public void setConceptSourceId(Integer conceptSourceId) { this.conceptSourceId = conceptSourceId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getHl7Code() { return hl7Code; }
    public void setHl7Code(String hl7Code) { this.hl7Code = hl7Code; }

    public String getUniqueId() { return uniqueId; }
    public void setUniqueId(String uniqueId) { this.uniqueId = uniqueId; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


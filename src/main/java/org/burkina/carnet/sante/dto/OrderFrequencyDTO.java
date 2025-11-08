package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class OrderFrequencyDTO {
    private Integer orderFrequencyId;
    private String name;
    private String description;
    private Double frequencyPerDay;
    private Integer conceptId;
    private Boolean retired;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public OrderFrequencyDTO() {}

    public OrderFrequencyDTO(String name, String description, Double frequencyPerDay) {
        this.name = name;
        this.description = description;
        this.frequencyPerDay = frequencyPerDay;
    }

    // Getters and Setters
    public Integer getOrderFrequencyId() { return orderFrequencyId; }
    public void setOrderFrequencyId(Integer orderFrequencyId) { this.orderFrequencyId = orderFrequencyId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getFrequencyPerDay() { return frequencyPerDay; }
    public void setFrequencyPerDay(Double frequencyPerDay) { this.frequencyPerDay = frequencyPerDay; }

    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


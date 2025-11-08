package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class OrderSetDTO {
    private Integer orderSetId;
    private String name;
    private String description;
    private String operator; // ALL, ONE, ANY
    private Integer categoryConceptId;
    private Boolean retired;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public OrderSetDTO() {}

    // Getters and Setters
    public Integer getOrderSetId() { return orderSetId; }
    public void setOrderSetId(Integer orderSetId) { this.orderSetId = orderSetId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public Integer getCategoryConceptId() { return categoryConceptId; }
    public void setCategoryConceptId(Integer categoryConceptId) { this.categoryConceptId = categoryConceptId; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


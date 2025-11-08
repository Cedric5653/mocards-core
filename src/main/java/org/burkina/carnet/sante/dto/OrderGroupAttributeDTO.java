package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class OrderGroupAttributeDTO {
    private Integer orderGroupAttributeId;
    private Integer orderGroupId;
    private String attributeType;
    private String value;
    private Boolean preferred;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public OrderGroupAttributeDTO() {}

    // Getters and Setters
    public Integer getOrderGroupAttributeId() { return orderGroupAttributeId; }
    public void setOrderGroupAttributeId(Integer orderGroupAttributeId) { this.orderGroupAttributeId = orderGroupAttributeId; }

    public Integer getOrderGroupId() { return orderGroupId; }
    public void setOrderGroupId(Integer orderGroupId) { this.orderGroupId = orderGroupId; }

    public String getAttributeType() { return attributeType; }
    public void setAttributeType(String attributeType) { this.attributeType = attributeType; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


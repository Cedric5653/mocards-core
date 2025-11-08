package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class OrderTypeDTO {
    private Integer orderTypeId;
    private String name;
    private String description;
    private String javaClassName;
    private Integer parentId;
    private Boolean retired;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public OrderTypeDTO() {}

    public OrderTypeDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public Integer getOrderTypeId() { return orderTypeId; }
    public void setOrderTypeId(Integer orderTypeId) { this.orderTypeId = orderTypeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getJavaClassName() { return javaClassName; }
    public void setJavaClassName(String javaClassName) { this.javaClassName = javaClassName; }

    public Integer getParentId() { return parentId; }
    public void setParentId(Integer parentId) { this.parentId = parentId; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


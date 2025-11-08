package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class OrderSetMemberDTO {
    private Integer orderSetMemberId;
    private Integer orderSetId;
    private Integer orderTypeId;
    private Integer conceptId;
    private String orderTemplate;
    private String orderTemplateType;
    private Double sortWeight;
    private Boolean retired;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public OrderSetMemberDTO() {}

    // Getters and Setters
    public Integer getOrderSetMemberId() { return orderSetMemberId; }
    public void setOrderSetMemberId(Integer orderSetMemberId) { this.orderSetMemberId = orderSetMemberId; }

    public Integer getOrderSetId() { return orderSetId; }
    public void setOrderSetId(Integer orderSetId) { this.orderSetId = orderSetId; }

    public Integer getOrderTypeId() { return orderTypeId; }
    public void setOrderTypeId(Integer orderTypeId) { this.orderTypeId = orderTypeId; }

    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }

    public String getOrderTemplate() { return orderTemplate; }
    public void setOrderTemplate(String orderTemplate) { this.orderTemplate = orderTemplate; }

    public String getOrderTemplateType() { return orderTemplateType; }
    public void setOrderTemplateType(String orderTemplateType) { this.orderTemplateType = orderTemplateType; }

    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class OrderGroupDTO {
    private Integer orderGroupId;
    private Integer patientId;
    private Integer encounterId;
    private Integer orderGroupReason;
    private Integer parentOrderGroupId;
    private Integer previousOrderGroupId;
    private Double sortWeight;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public OrderGroupDTO() {}

    public OrderGroupDTO(Integer patientId, Integer encounterId) {
        this.patientId = patientId;
        this.encounterId = encounterId;
    }

    // Getters and Setters
    public Integer getOrderGroupId() { return orderGroupId; }
    public void setOrderGroupId(Integer orderGroupId) { this.orderGroupId = orderGroupId; }

    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }

    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }

    public Integer getOrderGroupReason() { return orderGroupReason; }
    public void setOrderGroupReason(Integer orderGroupReason) { this.orderGroupReason = orderGroupReason; }

    public Integer getParentOrderGroupId() { return parentOrderGroupId; }
    public void setParentOrderGroupId(Integer parentOrderGroupId) { this.parentOrderGroupId = parentOrderGroupId; }

    public Integer getPreviousOrderGroupId() { return previousOrderGroupId; }
    public void setPreviousOrderGroupId(Integer previousOrderGroupId) { this.previousOrderGroupId = previousOrderGroupId; }

    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


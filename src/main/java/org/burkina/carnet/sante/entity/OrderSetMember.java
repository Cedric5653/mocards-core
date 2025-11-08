package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * OrderSetMember - Membre d'un ensemble d'ordres
 */
@Entity
@Table(name = "order_set_member")
public class OrderSetMember {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_set_member_id")
    private Integer orderSetMemberId;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_set_id", nullable = false)
    private OrderSet orderSet;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_type_id")
    private OrderType orderType;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id")
    private Concept concept;
    
    @Column(name = "order_template", columnDefinition = "TEXT")
    private String orderTemplate;
    
    @Column(name = "order_template_type", length = 255)
    private String orderTemplateType;
    
    @Column(name = "sort_weight")
    private Double sortWeight;
    
    @Column(name = "retired", nullable = false)
    private Boolean retired = false;
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "uuid", nullable = false, length = 38, unique = true)
    private String uuid = UUID.randomUUID().toString();

    // Getters and Setters
    public Integer getOrderSetMemberId() { return orderSetMemberId; }
    public void setOrderSetMemberId(Integer orderSetMemberId) { this.orderSetMemberId = orderSetMemberId; }

    public OrderSet getOrderSet() { return orderSet; }
    public void setOrderSet(OrderSet orderSet) { this.orderSet = orderSet; }

    public OrderType getOrderType() { return orderType; }
    public void setOrderType(OrderType orderType) { this.orderType = orderType; }

    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }

    public String getOrderTemplate() { return orderTemplate; }
    public void setOrderTemplate(String orderTemplate) { this.orderTemplate = orderTemplate; }

    public String getOrderTemplateType() { return orderTemplateType; }
    public void setOrderTemplateType(String orderTemplateType) { this.orderTemplateType = orderTemplateType; }

    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }

    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }

    public Integer getRetiredBy() { return retiredBy; }
    public void setRetiredBy(Integer retiredBy) { this.retiredBy = retiredBy; }

    public LocalDateTime getDateRetired() { return dateRetired; }
    public void setDateRetired(LocalDateTime dateRetired) { this.dateRetired = dateRetired; }

    public String getRetireReason() { return retireReason; }
    public void setRetireReason(String retireReason) { this.retireReason = retireReason; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public Integer getChangedBy() { return changedBy; }
    public void setChangedBy(Integer changedBy) { this.changedBy = changedBy; }

    public LocalDateTime getDateChanged() { return dateChanged; }
    public void setDateChanged(LocalDateTime dateChanged) { this.dateChanged = dateChanged; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


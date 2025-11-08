package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * OrderGroup - Groupement d'ordres pour une consultation
 */
@Entity
@Table(name = "order_group")
public class OrderGroup {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_group_id")
    private Integer orderGroupId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_id", nullable = false)
    private Encounter encounter;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_group_reason")
    private Concept orderGroupReason;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_order_group")
    private OrderGroup parentOrderGroup;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_order_group")
    private OrderGroup previousOrderGroup;
    
    @Column(name = "sort_weight")
    private Double sortWeight;
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "voided", nullable = false)
    private Boolean voided = false;
    
    @Column(name = "voided_by")
    private Integer voidedBy;
    
    @Column(name = "date_voided")
    private LocalDateTime dateVoided;
    
    @Column(name = "void_reason", length = 255)
    private String voidReason;
    
    @Column(name = "uuid", nullable = false, length = 38, unique = true)
    private String uuid = UUID.randomUUID().toString();
    
    // Getters and Setters
    public Integer getOrderGroupId() { return orderGroupId; }
    public void setOrderGroupId(Integer orderGroupId) { this.orderGroupId = orderGroupId; }
    
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    
    public Encounter getEncounter() { return encounter; }
    public void setEncounter(Encounter encounter) { this.encounter = encounter; }
    
    public Concept getOrderGroupReason() { return orderGroupReason; }
    public void setOrderGroupReason(Concept orderGroupReason) { this.orderGroupReason = orderGroupReason; }
    
    public OrderGroup getParentOrderGroup() { return parentOrderGroup; }
    public void setParentOrderGroup(OrderGroup parentOrderGroup) { this.parentOrderGroup = parentOrderGroup; }
    
    public OrderGroup getPreviousOrderGroup() { return previousOrderGroup; }
    public void setPreviousOrderGroup(OrderGroup previousOrderGroup) { this.previousOrderGroup = previousOrderGroup; }
    
    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public Integer getChangedBy() { return changedBy; }
    public void setChangedBy(Integer changedBy) { this.changedBy = changedBy; }
    
    public LocalDateTime getDateChanged() { return dateChanged; }
    public void setDateChanged(LocalDateTime dateChanged) { this.dateChanged = dateChanged; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public Integer getVoidedBy() { return voidedBy; }
    public void setVoidedBy(Integer voidedBy) { this.voidedBy = voidedBy; }
    
    public LocalDateTime getDateVoided() { return dateVoided; }
    public void setDateVoided(LocalDateTime dateVoided) { this.dateVoided = dateVoided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


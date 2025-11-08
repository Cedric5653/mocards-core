package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * OrderFrequency - Fréquences d'administration des médicaments
 */
@Entity
@Table(name = "order_frequency")
public class OrderFrequency {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_frequency_id")
    private Integer orderFrequencyId;
    
    @Column(name = "name", nullable = false, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "frequency_per_day")
    private Double frequencyPerDay;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id")
    private Concept concept;
    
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
    public Integer getOrderFrequencyId() { return orderFrequencyId; }
    public void setOrderFrequencyId(Integer orderFrequencyId) { this.orderFrequencyId = orderFrequencyId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getFrequencyPerDay() { return frequencyPerDay; }
    public void setFrequencyPerDay(Double frequencyPerDay) { this.frequencyPerDay = frequencyPerDay; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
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


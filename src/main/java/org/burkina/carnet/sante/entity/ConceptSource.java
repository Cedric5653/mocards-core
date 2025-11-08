package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * ConceptSource - Sources de concepts (SNOMED, LOINC, ICD10, etc.)
 */
@Entity
@Table(name = "concept_source")
public class ConceptSource {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_source_id")
    private Integer conceptSourceId;
    
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "hl7_code", length = 50)
    private String hl7Code;
    
    @Column(name = "unique_id", length = 250, unique = true)
    private String uniqueId;
    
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


package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * ConceptReferenceMap - Mapping d'un concept vers une terminologie externe
 * Permet de lier un concept interne à un code dans une source externe
 * (ex: Concept "Paludisme" → ICD-10 "B50.9")
 */
@Entity
@Table(name = "concept_reference_map")
public class ConceptReferenceMap {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_map_id")
    private Integer conceptMapId;
    
    /**
     * Le concept qui est mappé
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;
    
    /**
     * La source de référence (CIEL, SNOMED, ICD-10, etc.)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_source_id", nullable = false)
    private ConceptSource conceptSource;
    
    /**
     * Le type de mapping (SAME-AS, NARROWER-THAN, etc.)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_map_type_id", nullable = false)
    private ConceptMapType conceptMapType;
    
    /**
     * Code dans la source externe (ex: "B50.9" pour ICD-10)
     */
    @Column(name = "concept_reference_term_code", nullable = false, length = 255)
    private String conceptReferenceTermCode;
    
    /**
     * Nom/description du terme dans la source externe
     */
    @Column(name = "concept_reference_term_name", length = 255)
    private String conceptReferenceTermName;
    
    // Métadonnées d'audit
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "uuid", nullable = false, unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructeurs
    public ConceptReferenceMap() {}
    
    public ConceptReferenceMap(Concept concept, ConceptSource source, ConceptMapType mapType, String code) {
        this.concept = concept;
        this.conceptSource = source;
        this.conceptMapType = mapType;
        this.conceptReferenceTermCode = code;
    }
    
    // Getters et Setters
    public Integer getConceptMapId() {
        return conceptMapId;
    }
    
    public void setConceptMapId(Integer conceptMapId) {
        this.conceptMapId = conceptMapId;
    }
    
    public Concept getConcept() {
        return concept;
    }
    
    public void setConcept(Concept concept) {
        this.concept = concept;
    }
    
    public ConceptSource getConceptSource() {
        return conceptSource;
    }
    
    public void setConceptSource(ConceptSource conceptSource) {
        this.conceptSource = conceptSource;
    }
    
    public ConceptMapType getConceptMapType() {
        return conceptMapType;
    }
    
    public void setConceptMapType(ConceptMapType conceptMapType) {
        this.conceptMapType = conceptMapType;
    }
    
    public String getConceptReferenceTermCode() {
        return conceptReferenceTermCode;
    }
    
    public void setConceptReferenceTermCode(String conceptReferenceTermCode) {
        this.conceptReferenceTermCode = conceptReferenceTermCode;
    }
    
    public String getConceptReferenceTermName() {
        return conceptReferenceTermName;
    }
    
    public void setConceptReferenceTermName(String conceptReferenceTermName) {
        this.conceptReferenceTermName = conceptReferenceTermName;
    }
    
    public Integer getCreator() {
        return creator;
    }
    
    public void setCreator(Integer creator) {
        this.creator = creator;
    }
    
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }
    
    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }
    
    public Integer getChangedBy() {
        return changedBy;
    }
    
    public void setChangedBy(Integer changedBy) {
        this.changedBy = changedBy;
    }
    
    public LocalDateTime getDateChanged() {
        return dateChanged;
    }
    
    public void setDateChanged(LocalDateTime dateChanged) {
        this.dateChanged = dateChanged;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public String toString() {
        return "ConceptReferenceMap{" +
                "conceptMapId=" + conceptMapId +
                ", conceptReferenceTermCode='" + conceptReferenceTermCode + '\'' +
                ", source=" + (conceptSource != null ? conceptSource.getName() : null) +
                ", mapType=" + (conceptMapType != null ? conceptMapType.getName() : null) +
                '}';
    }
}

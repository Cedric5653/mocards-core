package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité ConceptName - Noms des concepts (support multi-langues)
 */
@Entity
@Table(name = "concept_name")
public class ConceptName {
    
    public static final String FULLY_SPECIFIED = "FULLY_SPECIFIED";
    public static final String SHORT = "SHORT";
    public static final String INDEX_TERM = "INDEX_TERM";
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_name_id")
    private Integer conceptNameId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;
    
    @Column(name = "name", length = 255)
    private String name;
    
    @Column(name = "locale", length = 50)
    private String locale = "fr";
    
    @Column(name = "locale_preferred")
    private Boolean localePreferred = false;
    
    @Column(name = "concept_name_type", length = 50)
    private String conceptNameType = FULLY_SPECIFIED;
    
    @Column(name = "voided")
    private Boolean voided = false;
    
    @Column(name = "voided_by")
    private Integer voidedBy;
    
    @Column(name = "date_voided")
    private LocalDateTime dateVoided;
    
    @Column(name = "void_reason", length = 255)
    private String voidReason;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructors
    public ConceptName() {}
    
    public ConceptName(String name, String locale) {
        this.name = name;
        this.locale = locale;
    }
    
    // Getters and Setters
    public Integer getConceptNameId() { return conceptNameId; }
    public void setConceptNameId(Integer conceptNameId) { this.conceptNameId = conceptNameId; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getLocale() { return locale; }
    public void setLocale(String locale) { this.locale = locale; }
    
    public Boolean getLocalePreferred() { return localePreferred; }
    public void setLocalePreferred(Boolean localePreferred) { this.localePreferred = localePreferred; }
    
    public String getConceptNameType() { return conceptNameType; }
    public void setConceptNameType(String conceptNameType) { this.conceptNameType = conceptNameType; }
    
    public Boolean getVoided() { return voided; }
    public void setVoided(Boolean voided) { this.voided = voided; }
    
    public Integer getVoidedBy() { return voidedBy; }
    public void setVoidedBy(Integer voidedBy) { this.voidedBy = voidedBy; }
    
    public LocalDateTime getDateVoided() { return dateVoided; }
    public void setDateVoided(LocalDateTime dateVoided) { this.dateVoided = dateVoided; }
    
    public String getVoidReason() { return voidReason; }
    public void setVoidReason(String voidReason) { this.voidReason = voidReason; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


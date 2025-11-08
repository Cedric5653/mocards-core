package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité Concept - Dictionnaire médical universel
 * Un concept représente une question, une observation, un diagnostic, etc.
 */
@Entity
@Table(name = "concept")
public class Concept {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_id")
    private Integer conceptId;
    
    // Relations vers les types et classes
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "datatype_id")
    private ConceptDatatype datatype;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id")
    private ConceptClass conceptClass;
    
    // Noms du concept (multi-langues)
    @OneToMany(mappedBy = "concept", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConceptName> names = new ArrayList<>();
    
    // Réponses possibles (pour les concepts de type CODED)
    @OneToMany(mappedBy = "concept", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConceptAnswer> answers = new ArrayList<>();
    
    // Sets de concepts (quand ce concept est parent d'un set)
    @OneToMany(mappedBy = "conceptSet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConceptSet> conceptSets = new ArrayList<>();
    
    // Questions pour lesquelles ce concept est une réponse possible
    @OneToMany(mappedBy = "answerConcept", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConceptAnswer> questionsWhereAnswer = new ArrayList<>();
    
    // Mappings vers terminologies externes (CIEL, SNOMED, ICD-10, etc.)
    @OneToMany(mappedBy = "concept", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConceptReferenceMap> conceptMappings = new ArrayList<>();
    
    // Métadonnées
    @Column(name = "is_set")
    private Boolean isSet = false;
    
    @Column(name = "version")
    private String version;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "retired")
    private Boolean retired = false;
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructors
    public Concept() {}
    
    public Concept(Integer conceptId) {
        this.conceptId = conceptId;
    }
    
    // Getters and Setters
    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }
    
    public ConceptDatatype getDatatype() { return datatype; }
    public void setDatatype(ConceptDatatype datatype) { this.datatype = datatype; }
    
    public ConceptClass getConceptClass() { return conceptClass; }
    public void setConceptClass(ConceptClass conceptClass) { this.conceptClass = conceptClass; }
    
    public List<ConceptName> getNames() { return names; }
    public void setNames(List<ConceptName> names) { this.names = names; }
    
    public List<ConceptAnswer> getAnswers() { return answers; }
    public void setAnswers(List<ConceptAnswer> answers) { this.answers = answers; }
    
    public Boolean getIsSet() { return isSet; }
    public void setIsSet(Boolean isSet) { this.isSet = isSet; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public Integer getChangedBy() { return changedBy; }
    public void setChangedBy(Integer changedBy) { this.changedBy = changedBy; }
    
    public LocalDateTime getDateChanged() { return dateChanged; }
    public void setDateChanged(LocalDateTime dateChanged) { this.dateChanged = dateChanged; }
    
    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }
    
    public Integer getRetiredBy() { return retiredBy; }
    public void setRetiredBy(Integer retiredBy) { this.retiredBy = retiredBy; }
    
    public LocalDateTime getDateRetired() { return dateRetired; }
    public void setDateRetired(LocalDateTime dateRetired) { this.dateRetired = dateRetired; }
    
    public String getRetireReason() { return retireReason; }
    public void setRetireReason(String retireReason) { this.retireReason = retireReason; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
    
    // Helper methods
    public void addName(ConceptName name) {
        names.add(name);
        name.setConcept(this);
    }
    
    public void addAnswer(ConceptAnswer answer) {
        answers.add(answer);
        answer.setConcept(this);
    }
    
    public List<ConceptSet> getConceptSets() { return conceptSets; }
    public void setConceptSets(List<ConceptSet> conceptSets) { this.conceptSets = conceptSets; }
    
    public void addConceptSet(ConceptSet conceptSet) {
        conceptSets.add(conceptSet);
        conceptSet.setConceptSet(this);
    }
    
    public List<ConceptAnswer> getQuestionsWhereAnswer() { return questionsWhereAnswer; }
    public void setQuestionsWhereAnswer(List<ConceptAnswer> questionsWhereAnswer) { this.questionsWhereAnswer = questionsWhereAnswer; }
    
    public List<ConceptReferenceMap> getConceptMappings() { return conceptMappings; }
    public void setConceptMappings(List<ConceptReferenceMap> conceptMappings) { this.conceptMappings = conceptMappings; }
    
    public void addConceptMapping(ConceptReferenceMap mapping) {
        conceptMappings.add(mapping);
        mapping.setConcept(this);
    }
    
    public ConceptName getPreferredName(String locale) {
        return names.stream()
            .filter(n -> locale.equals(n.getLocale()) && Boolean.TRUE.equals(n.getLocalePreferred()))
            .findFirst()
            .orElse(names.isEmpty() ? null : names.get(0));
    }
}


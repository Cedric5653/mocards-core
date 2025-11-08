package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité Obs - Observations médicales
 * Stocke les résultats d'examens, diagnostics, signes vitaux, etc.
 */
@Entity
@Table(name = "obs")
public class Obs {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "obs_id")
    private Integer obsId;
    
    // Relations principales
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_id")
    private Encounter encounter;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;
    
    // Groupe d'observations (pour obs complexes)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "obs_group_id")
    private Obs obsGroup;
    
    @OneToMany(mappedBy = "obsGroup", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Obs> groupMembers = new ArrayList<>();
    
    // Valeurs selon le type (un seul sera renseigné selon le datatype du concept)
    @Column(name = "value_text")
    private String valueText;
    
    @Column(name = "value_numeric")
    private Double valueNumeric;
    
    @Column(name = "value_datetime")
    private LocalDateTime valueDatetime;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "value_coded")
    private Concept valueCoded;
    
    @Column(name = "value_coded_name_id")
    private Integer valueCodedNameId;
    
    @Column(name = "value_modifier")
    private String valueModifier;
    
    @Column(name = "value_boolean")
    private Boolean valueBoolean;
    
    // Métadonnées
    @Column(name = "obs_datetime", nullable = false)
    private LocalDateTime obsDatetime = LocalDateTime.now();
    
    @Column(name = "accession_number")
    private String accessionNumber;
    
    @Column(name = "comment")
    private String comment;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "voided")
    private Boolean voided = false;
    
    @Column(name = "voided_by")
    private Integer voidedBy;
    
    @Column(name = "date_voided")
    private LocalDateTime dateVoided;
    
    @Column(name = "void_reason", length = 255)
    private String voidReason;
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructors
    public Obs() {}
    
    public Obs(Integer obsId) {
        this.obsId = obsId;
    }
    
    // Getters and Setters
    public Integer getObsId() { return obsId; }
    public void setObsId(Integer obsId) { this.obsId = obsId; }
    
    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public Encounter getEncounter() { return encounter; }
    public void setEncounter(Encounter encounter) { this.encounter = encounter; }
    
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    
    public Obs getObsGroup() { return obsGroup; }
    public void setObsGroup(Obs obsGroup) { this.obsGroup = obsGroup; }
    
    public List<Obs> getGroupMembers() { return groupMembers; }
    public void setGroupMembers(List<Obs> groupMembers) { this.groupMembers = groupMembers; }
    
    public String getValueText() { return valueText; }
    public void setValueText(String valueText) { this.valueText = valueText; }
    
    public Double getValueNumeric() { return valueNumeric; }
    public void setValueNumeric(Double valueNumeric) { this.valueNumeric = valueNumeric; }
    
    public LocalDateTime getValueDatetime() { return valueDatetime; }
    public void setValueDatetime(LocalDateTime valueDatetime) { this.valueDatetime = valueDatetime; }
    
    public Concept getValueCoded() { return valueCoded; }
    public void setValueCoded(Concept valueCoded) { this.valueCoded = valueCoded; }
    
    public Integer getValueCodedNameId() { return valueCodedNameId; }
    public void setValueCodedNameId(Integer valueCodedNameId) { this.valueCodedNameId = valueCodedNameId; }
    
    public String getValueModifier() { return valueModifier; }
    public void setValueModifier(String valueModifier) { this.valueModifier = valueModifier; }
    
    public Boolean getValueBoolean() { return valueBoolean; }
    public void setValueBoolean(Boolean valueBoolean) { this.valueBoolean = valueBoolean; }
    
    public LocalDateTime getObsDatetime() { return obsDatetime; }
    public void setObsDatetime(LocalDateTime obsDatetime) { this.obsDatetime = obsDatetime; }
    
    public String getAccessionNumber() { return accessionNumber; }
    public void setAccessionNumber(String accessionNumber) { this.accessionNumber = accessionNumber; }
    
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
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
    
    // Helper methods
    public void addGroupMember(Obs obs) {
        groupMembers.add(obs);
        obs.setObsGroup(this);
    }
    
    /**
     * Retourne la valeur selon le type du concept
     */
    public Object getValue() {
        if (getConcept() == null || getConcept().getDatatype() == null) {
            return null;
        }
        
        String datatype = getConcept().getDatatype().getName();
        
        switch (datatype) {
            case "TEXT":
                return valueText;
            case "NUMERIC":
                return valueNumeric;
            case "CODED":
                return valueCoded;
            case "BOOLEAN":
                return valueBoolean;
            case "DATE":
            case "DATETIME":
                return valueDatetime;
            default:
                return valueText;
        }
    }
}


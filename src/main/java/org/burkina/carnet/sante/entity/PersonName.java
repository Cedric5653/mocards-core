package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité PersonName - Noms des personnes
 */
@Entity
@Table(name = "person_name")
public class PersonName {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_name_id")
    private Integer personNameId;
    
    // Relation JPA vers Person
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id")
    private Person person;
    
    @Column(name = "preferred")
    private Boolean preferred = false;
    
    @Column(name = "person_given_name", length = 50)
    private String personGivenName;
    
    @Column(name = "person_middle_name", length = 50)
    private String personMiddleName;
    
    @Column(name = "person_family_name", length = 50)
    private String personFamilyName;
    
    @Column(name = "person_family_name_prefix", length = 50)
    private String personFamilyNamePrefix;
    
    @Column(name = "person_family_name_suffix", length = 50)
    private String personFamilyNameSuffix;
    
    @Column(name = "degree", length = 50)
    private String degree;
    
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
    
    @Column(name = "void_reason")
    private String voidReason;
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Getters and Setters
    public Integer getPersonNameId() { return personNameId; }
    public void setPersonNameId(Integer personNameId) { this.personNameId = personNameId; }
    
    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
    
    // Helper pour compatibilité
    public Integer getPersonId() { return person != null ? person.getPersonId() : null; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public String getPersonGivenName() { return personGivenName; }
    public void setPersonGivenName(String personGivenName) { this.personGivenName = personGivenName; }
    
    public String getPersonMiddleName() { return personMiddleName; }
    public void setPersonMiddleName(String personMiddleName) { this.personMiddleName = personMiddleName; }
    
    public String getPersonFamilyName() { return personFamilyName; }
    public void setPersonFamilyName(String personFamilyName) { this.personFamilyName = personFamilyName; }
    
    public String getPersonFamilyNamePrefix() { return personFamilyNamePrefix; }
    public void setPersonFamilyNamePrefix(String personFamilyNamePrefix) { this.personFamilyNamePrefix = personFamilyNamePrefix; }
    
    public String getPersonFamilyNameSuffix() { return personFamilyNameSuffix; }
    public void setPersonFamilyNameSuffix(String personFamilyNameSuffix) { this.personFamilyNameSuffix = personFamilyNameSuffix; }
    
    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }
    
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
    
    // Méthode helper pour obtenir le nom complet
    public String getFullName() {
        StringBuilder fullName = new StringBuilder();
        
        if (personGivenName != null && !personGivenName.isEmpty()) {
            fullName.append(personGivenName);
        }
        if (personMiddleName != null && !personMiddleName.isEmpty()) {
            fullName.append(" ").append(personMiddleName);
        }
        if (personFamilyNamePrefix != null && !personFamilyNamePrefix.isEmpty()) {
            fullName.append(" ").append(personFamilyNamePrefix);
        }
        if (personFamilyName != null && !personFamilyName.isEmpty()) {
            fullName.append(" ").append(personFamilyName);
        }
        if (personFamilyNameSuffix != null && !personFamilyNameSuffix.isEmpty()) {
            fullName.append(" ").append(personFamilyNameSuffix);
        }
        if (degree != null && !degree.isEmpty()) {
            fullName.append(", ").append(degree);
        }
        
        return fullName.toString().trim();
    }
}


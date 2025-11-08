package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité Provider - Prescripteurs/Médecins
 * Représente un soignant (médecin, infirmier, etc.)
 */
@Entity
@Table(name = "provider")
public class Provider {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "provider_id")
    private Integer providerId;
    
    // Relations principales
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id")
    private Person person;
    
    @Column(name = "identifier", unique = true)
    private String identifier; // Numéro d'identification du prescripteur
    
    // Rôle et spécialité
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role")
    private Concept role; // Ex: "Médecin", "Infirmier", etc.
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "speciality")
    private Concept speciality; // Ex: "Médecin généraliste", "Cardiologue", etc.
    
    @Column(name = "name")
    private String name; // Nom complet du prescripteur
    
    @Column(name = "retired")
    private Boolean retired = false;
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructors
    public Provider() {}
    
    public Provider(Integer providerId) {
        this.providerId = providerId;
    }
    
    // Getters and Setters
    public Integer getProviderId() { return providerId; }
    public void setProviderId(Integer providerId) { this.providerId = providerId; }
    
    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
    
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    
    public Concept getRole() { return role; }
    public void setRole(Concept role) { this.role = role; }
    
    public Concept getSpeciality() { return speciality; }
    public void setSpeciality(Concept speciality) { this.speciality = speciality; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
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
    
    // Helper methods
    public String getDisplayName() {
        if (name != null && !name.isEmpty()) {
            return name;
        }
        if (person != null && person.getPreferredName() != null) {
            return person.getPreferredName().getPersonGivenName() + " " + 
                   (person.getPreferredName().getPersonFamilyName() != null ? person.getPreferredName().getPersonFamilyName() : "");
        }
        return identifier != null ? identifier : "Provider #" + providerId;
    }
}


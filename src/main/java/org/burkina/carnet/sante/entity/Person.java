package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entité Person - Informations personnelles de base
 */
@Entity
@Table(name = "person")
public class Person {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer personId;
    
    // Relations JPA
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonName> names = new ArrayList<>();

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonAddress> addresses = new ArrayList<>();

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonAttribute> attributes = new ArrayList<>();

    @OneToOne(mappedBy = "person", cascade = CascadeType.ALL)
    private User user;
    
    @Column(name = "gender", length = 1)
    private String gender;
    
    @Column(name = "birthdate")
    private LocalDate birthdate;
    
    @Column(name = "birthdate_estimated")
    private Boolean birthdateEstimated = false;
    
    @Column(name = "dead")
    private Boolean dead = false;
    
    @Column(name = "death_date")
    private LocalDateTime deathDate;
    
    @Column(name = "cause_of_death")
    private Integer causeOfDeath;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "changed_by")
    private Integer changedBy;
    
    @Column(name = "date_changed")
    private LocalDateTime dateChanged;
    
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
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public LocalDate getBirthdate() { return birthdate; }
    public void setBirthdate(LocalDate birthdate) { this.birthdate = birthdate; }
    
    public Boolean getBirthdateEstimated() { return birthdateEstimated; }
    public void setBirthdateEstimated(Boolean birthdateEstimated) { this.birthdateEstimated = birthdateEstimated; }
    
    public Boolean getDead() { return dead; }
    public void setDead(Boolean dead) { this.dead = dead; }
    
    public LocalDateTime getDeathDate() { return deathDate; }
    public void setDeathDate(LocalDateTime deathDate) { this.deathDate = deathDate; }
    
    public Integer getCauseOfDeath() { return causeOfDeath; }
    public void setCauseOfDeath(Integer causeOfDeath) { this.causeOfDeath = causeOfDeath; }
    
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
    
    // Relations
    public List<PersonName> getNames() { return names; }
    public void setNames(List<PersonName> names) { this.names = names; }

    public List<PersonAddress> getAddresses() { return addresses; }
    public void setAddresses(List<PersonAddress> addresses) { this.addresses = addresses; }

    public List<PersonAttribute> getAttributes() { return attributes; }
    public void setAttributes(List<PersonAttribute> attributes) { this.attributes = attributes; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    // Helper methods
    public PersonName getPreferredName() {
        return names.stream()
            .filter(n -> n.getPreferred() != null && n.getPreferred())
            .findFirst()
            .orElse(null);
    }
    
    public void addName(PersonName name) {
        names.add(name);
        name.setPerson(this);
    }

    public void addAddress(PersonAddress address) {
        addresses.add(address);
        address.setPerson(this);
    }

    public void addAttribute(PersonAttribute attribute) {
        attributes.add(attribute);
        attribute.setPerson(this);
    }
}


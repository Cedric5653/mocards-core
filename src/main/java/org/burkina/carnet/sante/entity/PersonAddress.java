package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité PersonAddress - Adresses des personnes
 * Stocke les adresses physiques et de contact
 */
@Entity
@Table(name = "person_address")
public class PersonAddress {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_address_id")
    private Integer personAddressId;
    
    // Relation avec Person
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id", nullable = false)
    private Person person;
    
    // Type d'adresse
    @Column(name = "preferred")
    private Boolean preferred = false; // Adresse préférée
    
    @Column(name = "address1", length = 255)
    private String address1; // Rue, numéro
    
    @Column(name = "address2", length = 255)
    private String address2; // Complément d'adresse
    
    @Column(name = "city_village", length = 255)
    private String cityVillage; // Ville/Village
    
    @Column(name = "state_province", length = 255)
    private String stateProvince; // Région/Province
    
    @Column(name = "postal_code", length = 50)
    private String postalCode; // Code postal
    
    @Column(name = "country", length = 50)
    private String country; // Pays
    
    @Column(name = "latitude")
    private Double latitude; // Coordonnées GPS
    
    @Column(name = "longitude")
    private Double longitude; // Coordonnées GPS
    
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
    public PersonAddress() {}
    
    public PersonAddress(Integer personAddressId) {
        this.personAddressId = personAddressId;
    }
    
    // Getters and Setters
    public Integer getPersonAddressId() { return personAddressId; }
    public void setPersonAddressId(Integer personAddressId) { this.personAddressId = personAddressId; }
    
    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
    
    public Boolean getPreferred() { return preferred; }
    public void setPreferred(Boolean preferred) { this.preferred = preferred; }
    
    public String getAddress1() { return address1; }
    public void setAddress1(String address1) { this.address1 = address1; }
    
    public String getAddress2() { return address2; }
    public void setAddress2(String address2) { this.address2 = address2; }
    
    public String getCityVillage() { return cityVillage; }
    public void setCityVillage(String cityVillage) { this.cityVillage = cityVillage; }
    
    public String getStateProvince() { return stateProvince; }
    public void setStateProvince(String stateProvince) { this.stateProvince = stateProvince; }
    
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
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
    
    // Helper method
    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();
        if (address1 != null) sb.append(address1);
        if (address2 != null) sb.append(", ").append(address2);
        if (cityVillage != null) sb.append(", ").append(cityVillage);
        if (stateProvince != null) sb.append(", ").append(stateProvince);
        if (postalCode != null) sb.append(" ").append(postalCode);
        if (country != null) sb.append(", ").append(country);
        return sb.toString();
    }
}


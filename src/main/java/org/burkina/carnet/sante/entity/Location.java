package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité Location - Lieux/Structures de santé
 */
@Entity
@Table(name = "location")
public class Location {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "location_id")
    private Integer locationId;
    
    @Column(name = "name", length = 255)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "address1", length = 255)
    private String address1;
    
    @Column(name = "address2", length = 255)
    private String address2;
    
    @Column(name = "city_village", length = 255)
    private String cityVillage;
    
    @Column(name = "state_province", length = 255)
    private String stateProvince;
    
    @Column(name = "postal_code", length = 50)
    private String postalCode;
    
    @Column(name = "country", length = 50)
    private String country;
    
    @Column(name = "latitude", length = 50)
    private String latitude;
    
    @Column(name = "longitude", length = 50)
    private String longitude;
    
    @Column(name = "creator")
    private Integer creator;
    
    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "county_district", length = 255)
    private String countyDistrict;
    
    @Column(name = "address3", length = 255)
    private String address3;
    
    @Column(name = "address4", length = 255)
    private String address4;
    
    @Column(name = "address5", length = 255)
    private String address5;
    
    @Column(name = "address6", length = 255)
    private String address6;
    
    @Column(name = "retired")
    private Boolean retired = false;
    
    @Column(name = "retired_by")
    private Integer retiredBy;
    
    @Column(name = "date_retired")
    private LocalDateTime dateRetired;
    
    @Column(name = "retire_reason", length = 255)
    private String retireReason;
    
    @Column(name = "parent_location")
    private Integer parentLocation;
    
    @Column(name = "uuid", unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Getters and Setters
    public Integer getLocationId() { return locationId; }
    public void setLocationId(Integer locationId) { this.locationId = locationId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getAddress1() { return address1; }
    public void setAddress1(String address1) { this.address1 = address1; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


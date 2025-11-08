package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * MedicationDispense - Dispensation de médicaments
 * Conforme HL7 FHIR MedicationDispense
 */
@Entity
@Table(name = "medication_dispense")
public class MedicationDispense {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medication_dispense_id")
    private Integer medicationDispenseId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "encounter_id")
    private Encounter encounter;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "concept_id", nullable = false)
    private Concept concept;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_id")
    private Drug drug;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private Location location;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dispenser")
    private Provider dispenser;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_order_id")
    private DrugOrder drugOrder;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status")
    private Concept status;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "status_reason")
    private Concept statusReason;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type")
    private Concept type;
    
    @Column(name = "quantity")
    private Double quantity;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quantity_units")
    private Concept quantityUnits;
    
    @Column(name = "dose")
    private Double dose;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dose_units")
    private Concept doseUnits;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route")
    private Concept route;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "frequency")
    private Concept frequency;
    
    @Column(name = "as_needed")
    private Boolean asNeeded = false;
    
    @Column(name = "dosing_instructions", columnDefinition = "TEXT")
    private String dosingInstructions;
    
    @Column(name = "when_prepared")
    private LocalDateTime whenPrepared;
    
    @Column(name = "when_handed_over")
    private LocalDateTime whenHandedOver;
    
    @Column(name = "substitution_reason")
    private Integer substitutionReason;
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "voided", nullable = false)
    private Boolean voided = false;
    
    @Column(name = "voided_by")
    private Integer voidedBy;
    
    @Column(name = "date_voided")
    private LocalDateTime dateVoided;
    
    @Column(name = "void_reason", length = 255)
    private String voidReason;
    
    @Column(name = "uuid", nullable = false, length = 38, unique = true)
    private String uuid = UUID.randomUUID().toString();
    
    // Getters and Setters
    public Integer getMedicationDispenseId() { return medicationDispenseId; }
    public void setMedicationDispenseId(Integer medicationDispenseId) { this.medicationDispenseId = medicationDispenseId; }
    
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    
    public Encounter getEncounter() { return encounter; }
    public void setEncounter(Encounter encounter) { this.encounter = encounter; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public Drug getDrug() { return drug; }
    public void setDrug(Drug drug) { this.drug = drug; }
    
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    
    public Provider getDispenser() { return dispenser; }
    public void setDispenser(Provider dispenser) { this.dispenser = dispenser; }
    
    public DrugOrder getDrugOrder() { return drugOrder; }
    public void setDrugOrder(DrugOrder drugOrder) { this.drugOrder = drugOrder; }
    
    public Concept getStatus() { return status; }
    public void setStatus(Concept status) { this.status = status; }
    
    public Concept getStatusReason() { return statusReason; }
    public void setStatusReason(Concept statusReason) { this.statusReason = statusReason; }
    
    public Concept getType() { return type; }
    public void setType(Concept type) { this.type = type; }
    
    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }
    
    public Concept getQuantityUnits() { return quantityUnits; }
    public void setQuantityUnits(Concept quantityUnits) { this.quantityUnits = quantityUnits; }
    
    public Double getDose() { return dose; }
    public void setDose(Double dose) { this.dose = dose; }
    
    public Concept getDoseUnits() { return doseUnits; }
    public void setDoseUnits(Concept doseUnits) { this.doseUnits = doseUnits; }
    
    public Concept getRoute() { return route; }
    public void setRoute(Concept route) { this.route = route; }
    
    public Concept getFrequency() { return frequency; }
    public void setFrequency(Concept frequency) { this.frequency = frequency; }
    
    public Boolean getAsNeeded() { return asNeeded; }
    public void setAsNeeded(Boolean asNeeded) { this.asNeeded = asNeeded; }
    
    public String getDosingInstructions() { return dosingInstructions; }
    public void setDosingInstructions(String dosingInstructions) { this.dosingInstructions = dosingInstructions; }
    
    public LocalDateTime getWhenPrepared() { return whenPrepared; }
    public void setWhenPrepared(LocalDateTime whenPrepared) { this.whenPrepared = whenPrepared; }
    
    public LocalDateTime getWhenHandedOver() { return whenHandedOver; }
    public void setWhenHandedOver(LocalDateTime whenHandedOver) { this.whenHandedOver = whenHandedOver; }
    
    public Integer getSubstitutionReason() { return substitutionReason; }
    public void setSubstitutionReason(Integer substitutionReason) { this.substitutionReason = substitutionReason; }
    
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
}


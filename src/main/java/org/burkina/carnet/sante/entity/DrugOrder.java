package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité DrugOrder - Ordres de médicaments avec posologie détaillée
 */
@Entity
@Table(name = "drug_order")
public class DrugOrder {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id", insertable = false, updatable = false)
    private Integer orderId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_inventory_id")
    private Drug drug;
    
    @Column(name = "dose")
    private Double dose;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dose_units")
    private Concept doseUnits;
    
    @Column(name = "as_needed")
    private Boolean asNeeded = false;
    
    @Column(name = "dosing_type", length = 50)
    private String dosingType;
    
    @Column(name = "dosing_instructions", columnDefinition = "TEXT")
    private String dosingInstructions;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route")
    private Concept route;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "frequency")
    private Concept frequency;
    
    @Column(name = "duration")
    private Integer duration;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "duration_units")
    private Concept durationUnits;
    
    @Column(name = "quantity")
    private Double quantity;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quantity_units")
    private Concept quantityUnits;
    
    @Column(name = "dispense_as_written")
    private Boolean dispenseAsWritten = false;
    
    @Column(name = "num_refills")
    private Integer numRefills;
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    // Getters and Setters
    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    
    public Drug getDrug() { return drug; }
    public void setDrug(Drug drug) { this.drug = drug; }
    
    public Double getDose() { return dose; }
    public void setDose(Double dose) { this.dose = dose; }
    
    public Concept getDoseUnits() { return doseUnits; }
    public void setDoseUnits(Concept doseUnits) { this.doseUnits = doseUnits; }
    
    public Boolean getAsNeeded() { return asNeeded; }
    public void setAsNeeded(Boolean asNeeded) { this.asNeeded = asNeeded; }
    
    public String getDosingType() { return dosingType; }
    public void setDosingType(String dosingType) { this.dosingType = dosingType; }
    
    public String getDosingInstructions() { return dosingInstructions; }
    public void setDosingInstructions(String dosingInstructions) { this.dosingInstructions = dosingInstructions; }
    
    public Concept getRoute() { return route; }
    public void setRoute(Concept route) { this.route = route; }
    
    public Concept getFrequency() { return frequency; }
    public void setFrequency(Concept frequency) { this.frequency = frequency; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public Concept getDurationUnits() { return durationUnits; }
    public void setDurationUnits(Concept durationUnits) { this.durationUnits = durationUnits; }
    
    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }
    
    public Concept getQuantityUnits() { return quantityUnits; }
    public void setQuantityUnits(Concept quantityUnits) { this.quantityUnits = quantityUnits; }
    
    public Boolean getDispenseAsWritten() { return dispenseAsWritten; }
    public void setDispenseAsWritten(Boolean dispenseAsWritten) { this.dispenseAsWritten = dispenseAsWritten; }
    
    public Integer getNumRefills() { return numRefills; }
    public void setNumRefills(Integer numRefills) { this.numRefills = numRefills; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
    
    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }
}


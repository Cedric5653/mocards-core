package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

public class MedicationDispenseDTO {
    private Integer medicationDispenseId;
    private Integer patientId;
    private Integer encounterId;
    private Integer conceptId;
    private Integer drugId;
    private Integer locationId;
    private Integer dispenserId;
    private Integer drugOrderId;
    private Integer statusId;
    private Integer statusReasonId;
    private Integer typeId;
    private Double quantity;
    private Integer quantityUnitsId;
    private Double dose;
    private Integer doseUnitsId;
    private Integer routeId;
    private Integer frequencyId;
    private Boolean asNeeded;
    private String dosingInstructions;
    private LocalDateTime whenPrepared;
    private LocalDateTime whenHandedOver;
    private Integer creator;
    private LocalDateTime dateCreated;
    private String uuid;

    // Constructors
    public MedicationDispenseDTO() {}

    // Getters and Setters
    public Integer getMedicationDispenseId() { return medicationDispenseId; }
    public void setMedicationDispenseId(Integer medicationDispenseId) { this.medicationDispenseId = medicationDispenseId; }

    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }

    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }

    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }

    public Integer getDrugId() { return drugId; }
    public void setDrugId(Integer drugId) { this.drugId = drugId; }

    public Integer getLocationId() { return locationId; }
    public void setLocationId(Integer locationId) { this.locationId = locationId; }

    public Integer getDispenserId() { return dispenserId; }
    public void setDispenserId(Integer dispenserId) { this.dispenserId = dispenserId; }

    public Integer getDrugOrderId() { return drugOrderId; }
    public void setDrugOrderId(Integer drugOrderId) { this.drugOrderId = drugOrderId; }

    public Integer getStatusId() { return statusId; }
    public void setStatusId(Integer statusId) { this.statusId = statusId; }

    public Integer getStatusReasonId() { return statusReasonId; }
    public void setStatusReasonId(Integer statusReasonId) { this.statusReasonId = statusReasonId; }

    public Integer getTypeId() { return typeId; }
    public void setTypeId(Integer typeId) { this.typeId = typeId; }

    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }

    public Integer getQuantityUnitsId() { return quantityUnitsId; }
    public void setQuantityUnitsId(Integer quantityUnitsId) { this.quantityUnitsId = quantityUnitsId; }

    public Double getDose() { return dose; }
    public void setDose(Double dose) { this.dose = dose; }

    public Integer getDoseUnitsId() { return doseUnitsId; }
    public void setDoseUnitsId(Integer doseUnitsId) { this.doseUnitsId = doseUnitsId; }

    public Integer getRouteId() { return routeId; }
    public void setRouteId(Integer routeId) { this.routeId = routeId; }

    public Integer getFrequencyId() { return frequencyId; }
    public void setFrequencyId(Integer frequencyId) { this.frequencyId = frequencyId; }

    public Boolean getAsNeeded() { return asNeeded; }
    public void setAsNeeded(Boolean asNeeded) { this.asNeeded = asNeeded; }

    public String getDosingInstructions() { return dosingInstructions; }
    public void setDosingInstructions(String dosingInstructions) { this.dosingInstructions = dosingInstructions; }

    public LocalDateTime getWhenPrepared() { return whenPrepared; }
    public void setWhenPrepared(LocalDateTime whenPrepared) { this.whenPrepared = whenPrepared; }

    public LocalDateTime getWhenHandedOver() { return whenHandedOver; }
    public void setWhenHandedOver(LocalDateTime whenHandedOver) { this.whenHandedOver = whenHandedOver; }

    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }

    public LocalDateTime getDateCreated() { return dateCreated; }
    public void setDateCreated(LocalDateTime dateCreated) { this.dateCreated = dateCreated; }

    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}


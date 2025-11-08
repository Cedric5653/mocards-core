package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotNull;
import org.burkina.carnet.sante.entity.Order;

import java.time.LocalDateTime;

/**
 * DTO pour la création d'un ordre/prescription
 */
public class OrderCreateDTO {
    
    @NotNull(message = "Le patientId est obligatoire")
    private Integer patientId;
    
    @NotNull(message = "Le conceptId est obligatoire")
    private Integer conceptId;
    
    private Integer encounterId;
    
    private Integer ordererId; // ID du médecin prescripteur
    
    private String orderType = "DRUG"; // DRUG, TEST, CONSULTATION, etc.
    
    private String instructions;
    
    private String commentToFulfiller;
    
    private String accessionNumber;
    
    private LocalDateTime dateActivated;
    
    private LocalDateTime autoExpireDate;
    
    private LocalDateTime scheduledDate;
    
    private Order.Urgency urgency = Order.Urgency.ROUTINE;
    
    private Integer orderReasonId;
    
    private String orderReasonNonCoded;
    
    private Double sortWeight;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public OrderCreateDTO() {}
    
    // Getters and Setters
    public Integer getPatientId() { return patientId; }
    public void setPatientId(Integer patientId) { this.patientId = patientId; }
    
    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }
    
    public Integer getEncounterId() { return encounterId; }
    public void setEncounterId(Integer encounterId) { this.encounterId = encounterId; }
    
    public Integer getOrdererId() { return ordererId; }
    public void setOrdererId(Integer ordererId) { this.ordererId = ordererId; }
    
    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
    
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    
    public String getCommentToFulfiller() { return commentToFulfiller; }
    public void setCommentToFulfiller(String commentToFulfiller) { this.commentToFulfiller = commentToFulfiller; }
    
    public String getAccessionNumber() { return accessionNumber; }
    public void setAccessionNumber(String accessionNumber) { this.accessionNumber = accessionNumber; }
    
    public LocalDateTime getDateActivated() { return dateActivated; }
    public void setDateActivated(LocalDateTime dateActivated) { this.dateActivated = dateActivated; }
    
    public LocalDateTime getAutoExpireDate() { return autoExpireDate; }
    public void setAutoExpireDate(LocalDateTime autoExpireDate) { this.autoExpireDate = autoExpireDate; }
    
    public LocalDateTime getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDateTime scheduledDate) { this.scheduledDate = scheduledDate; }
    
    public Order.Urgency getUrgency() { return urgency; }
    public void setUrgency(Order.Urgency urgency) { this.urgency = urgency; }
    
    public Integer getOrderReasonId() { return orderReasonId; }
    public void setOrderReasonId(Integer orderReasonId) { this.orderReasonId = orderReasonId; }
    
    public String getOrderReasonNonCoded() { return orderReasonNonCoded; }
    public void setOrderReasonNonCoded(String orderReasonNonCoded) { this.orderReasonNonCoded = orderReasonNonCoded; }
    
    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


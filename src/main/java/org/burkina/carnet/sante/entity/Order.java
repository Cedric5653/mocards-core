package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Entité Order - Ordres et Prescriptions
 * Stocke les prescriptions de médicaments, examens, etc.
 */
@Entity
@Table(name = "orders")
public class Order {
    
    /**
     * État d'un ordre
     */
    public enum OrderAction {
        NEW,           // Nouvel ordre
        REVISE,        // Modification
        DISCONTINUE,   // Arrêt
        RENEW          // Renouvellement
    }
    
    /**
     * Urgence d'un ordre
     */
    public enum Urgency {
        ROUTINE,        // Routine
        STAT,           // Immédiat
        ON_SCHEDULED_DATE // À la date prévue
    }
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer orderId;
    
    // Relations principales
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
    @JoinColumn(name = "orderer")
    private User orderer; // Médecin prescripteur
    
    @Column(name = "order_type")
    private String orderType; // "DRUG", "TEST", "CONSULTATION", etc.
    
    // Dates et urgence
    @Column(name = "date_activated", nullable = false)
    private LocalDateTime dateActivated = LocalDateTime.now();
    
    @Column(name = "auto_expire_date")
    private LocalDateTime autoExpireDate;
    
    @Column(name = "date_stopped")
    private LocalDateTime dateStopped;
    
    @Column(name = "scheduled_date")
    private LocalDateTime scheduledDate;
    
    @Column(name = "urgency", length = 50)
    @Enumerated(EnumType.STRING)
    private Urgency urgency = Urgency.ROUTINE;
    
    // Instructions et commentaires
    @Column(name = "instructions", columnDefinition = "TEXT")
    private String instructions;
    
    @Column(name = "comment_to_fulfiller", columnDefinition = "TEXT")
    private String commentToFulfiller;
    
    @Column(name = "accession_number")
    private String accessionNumber;
    
    @Column(name = "order_number")
    private String orderNumber;
    
    // Raison d'arrêt
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_reason")
    private Concept orderReason;
    
    @Column(name = "order_reason_non_coded")
    private String orderReasonNonCoded;
    
    // Action et statut
    @Column(name = "action", length = 50)
    @Enumerated(EnumType.STRING)
    private OrderAction action = OrderAction.NEW;
    
    @Column(name = "sort_weight")
    private Double sortWeight;
    
    // Ordre précédent (pour discontinue/renew)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "previous_order_id")
    private Order previousOrder;
    
    // Métadonnées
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
    public Order() {}
    
    public Order(Integer orderId) {
        this.orderId = orderId;
    }
    
    // Getters and Setters
    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    
    public Encounter getEncounter() { return encounter; }
    public void setEncounter(Encounter encounter) { this.encounter = encounter; }
    
    public Concept getConcept() { return concept; }
    public void setConcept(Concept concept) { this.concept = concept; }
    
    public User getOrderer() { return orderer; }
    public void setOrderer(User orderer) { this.orderer = orderer; }
    
    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
    
    public LocalDateTime getDateActivated() { return dateActivated; }
    public void setDateActivated(LocalDateTime dateActivated) { this.dateActivated = dateActivated; }
    
    public LocalDateTime getAutoExpireDate() { return autoExpireDate; }
    public void setAutoExpireDate(LocalDateTime autoExpireDate) { this.autoExpireDate = autoExpireDate; }
    
    public LocalDateTime getDateStopped() { return dateStopped; }
    public void setDateStopped(LocalDateTime dateStopped) { this.dateStopped = dateStopped; }
    
    public LocalDateTime getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDateTime scheduledDate) { this.scheduledDate = scheduledDate; }
    
    public Urgency getUrgency() { return urgency; }
    public void setUrgency(Urgency urgency) { this.urgency = urgency; }
    
    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }
    
    public String getCommentToFulfiller() { return commentToFulfiller; }
    public void setCommentToFulfiller(String commentToFulfiller) { this.commentToFulfiller = commentToFulfiller; }
    
    public String getAccessionNumber() { return accessionNumber; }
    public void setAccessionNumber(String accessionNumber) { this.accessionNumber = accessionNumber; }
    
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    
    public Concept getOrderReason() { return orderReason; }
    public void setOrderReason(Concept orderReason) { this.orderReason = orderReason; }
    
    public String getOrderReasonNonCoded() { return orderReasonNonCoded; }
    public void setOrderReasonNonCoded(String orderReasonNonCoded) { this.orderReasonNonCoded = orderReasonNonCoded; }
    
    public OrderAction getAction() { return action; }
    public void setAction(OrderAction action) { this.action = action; }
    
    public Double getSortWeight() { return sortWeight; }
    public void setSortWeight(Double sortWeight) { this.sortWeight = sortWeight; }
    
    public Order getPreviousOrder() { return previousOrder; }
    public void setPreviousOrder(Order previousOrder) { this.previousOrder = previousOrder; }
    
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
    public boolean isActive() {
        return !voided && dateStopped == null;
    }
    
    public boolean isDiscontinued() {
        return dateStopped != null;
    }
    
    public boolean isExpired() {
        return autoExpireDate != null && LocalDateTime.now().isAfter(autoExpireDate);
    }
}


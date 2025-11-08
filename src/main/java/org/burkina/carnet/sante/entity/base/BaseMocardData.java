package org.burkina.carnet.sante.entity.base;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * BaseMocardData - Classe de base pour les entités de données MOCARD
 * (observations, encounters, orders, etc.)
 * 
 * Fournit les champs d'audit standard pour le système MOCARD :
 * - creator : ID de l'utilisateur qui a créé l'enregistrement
 * - dateCreated : Date/heure de création
 * - uuid : Identifiant unique universel
 * - voided : Indicateur d'annulation (soft delete pour données)
 * - changedBy : ID de l'utilisateur qui a modifié l'enregistrement
 * - dateChanged : Date/heure de dernière modification
 * - voidedBy : ID de l'utilisateur qui a annulé l'enregistrement
 * - dateVoided : Date/heure d'annulation
 * - voidReason : Raison de l'annulation
 */
@MappedSuperclass
public abstract class BaseMocardData {

    @Column(name = "creator")
    private Integer creator;

    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();

    @Column(name = "uuid", nullable = false, unique = true, length = 36)
    private String uuid = UUID.randomUUID().toString();

    @Column(name = "voided")
    private Boolean voided = false;

    @Column(name = "changed_by")
    private Integer changedBy;

    @Column(name = "date_changed")
    private LocalDateTime dateChanged;

    @Column(name = "voided_by")
    private Integer voidedBy;

    @Column(name = "date_voided")
    private LocalDateTime dateVoided;

    @Column(name = "void_reason")
    private String voidReason;

    // Getters and Setters

    public Integer getCreator() {
        return creator;
    }

    public void setCreator(Integer creator) {
        this.creator = creator;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public Boolean getVoided() {
        return voided;
    }

    public void setVoided(Boolean voided) {
        this.voided = voided;
    }

    public Integer getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(Integer changedBy) {
        this.changedBy = changedBy;
    }

    public LocalDateTime getDateChanged() {
        return dateChanged;
    }

    public void setDateChanged(LocalDateTime dateChanged) {
        this.dateChanged = dateChanged;
    }

    public Integer getVoidedBy() {
        return voidedBy;
    }

    public void setVoidedBy(Integer voidedBy) {
        this.voidedBy = voidedBy;
    }

    public LocalDateTime getDateVoided() {
        return dateVoided;
    }

    public void setDateVoided(LocalDateTime dateVoided) {
        this.dateVoided = dateVoided;
    }

    public String getVoidReason() {
        return voidReason;
    }

    public void setVoidReason(String voidReason) {
        this.voidReason = voidReason;
    }

    /**
     * Hook appelé avant la création (persist)
     */
    @PrePersist
    protected void onCreate() {
        if (dateCreated == null) {
            dateCreated = LocalDateTime.now();
        }
        if (uuid == null || uuid.isEmpty()) {
            uuid = UUID.randomUUID().toString();
        }
    }

    /**
     * Hook appelé avant la mise à jour
     */
    @PreUpdate
    protected void onUpdate() {
        dateChanged = LocalDateTime.now();
    }
}

package org.burkina.carnet.sante.entity.base;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * BaseMocardMetadata - Classe de base pour les entités de métadonnées MOCARD
 * (privilèges, rôles, types, etc.)
 * 
 * Fournit les champs d'audit standard pour le système MOCARD :
 * - creator : ID de l'utilisateur qui a créé l'enregistrement
 * - dateCreated : Date/heure de création
 * - uuid : Identifiant unique universel
 * - retired : Indicateur de retrait (soft delete pour métadonnées)
 * - changedBy : ID de l'utilisateur qui a modifié l'enregistrement
 * - dateChanged : Date/heure de dernière modification
 * - retiredBy : ID de l'utilisateur qui a retiré l'enregistrement
 * - dateRetired : Date/heure de retrait
 * - retireReason : Raison du retrait
 */
@MappedSuperclass
public abstract class BaseMocardMetadata {

    @Column(name = "creator")
    private Integer creator;

    @Column(name = "date_created")
    private LocalDateTime dateCreated = LocalDateTime.now();

    @Column(name = "uuid", nullable = false, unique = true, length = 36)
    private String uuid = UUID.randomUUID().toString();

    @Column(name = "retired")
    private Boolean retired = false;

    @Column(name = "changed_by")
    private Integer changedBy;

    @Column(name = "date_changed")
    private LocalDateTime dateChanged;

    @Column(name = "retired_by")
    private Integer retiredBy;

    @Column(name = "date_retired")
    private LocalDateTime dateRetired;

    @Column(name = "retire_reason")
    private String retireReason;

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

    public Boolean getRetired() {
        return retired;
    }

    public void setRetired(Boolean retired) {
        this.retired = retired;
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

    public Integer getRetiredBy() {
        return retiredBy;
    }

    public void setRetiredBy(Integer retiredBy) {
        this.retiredBy = retiredBy;
    }

    public LocalDateTime getDateRetired() {
        return dateRetired;
    }

    public void setDateRetired(LocalDateTime dateRetired) {
        this.dateRetired = dateRetired;
    }

    public String getRetireReason() {
        return retireReason;
    }

    public void setRetireReason(String retireReason) {
        this.retireReason = retireReason;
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

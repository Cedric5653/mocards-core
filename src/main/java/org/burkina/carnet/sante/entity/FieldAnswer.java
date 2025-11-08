package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * FieldAnswer - Réponse possible pour un Field de type CODED
 * Lie un Field à un Concept pour les listes de choix
 */
@Entity
@Table(name = "field_answer")
public class FieldAnswer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "field_answer_id")
    private Integer fieldAnswerId;
    
    // Relation avec Field
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "field_id", nullable = false)
    private Field field;
    
    // Concept réponse
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "answer", nullable = false)
    private Concept answer;
    
    @Column(name = "creator", nullable = false)
    private Integer creator;
    
    @Column(name = "date_created", nullable = false)
    private LocalDateTime dateCreated = LocalDateTime.now();
    
    @Column(name = "uuid", nullable = false, unique = true, length = 38)
    private String uuid = UUID.randomUUID().toString();
    
    // Constructeurs
    public FieldAnswer() {}
    
    public FieldAnswer(Field field, Concept answer) {
        this.field = field;
        this.answer = answer;
    }
    
    // Getters et Setters
    public Integer getFieldAnswerId() {
        return fieldAnswerId;
    }
    
    public void setFieldAnswerId(Integer fieldAnswerId) {
        this.fieldAnswerId = fieldAnswerId;
    }
    
    public Field getField() {
        return field;
    }
    
    public void setField(Field field) {
        this.field = field;
    }
    
    public Concept getAnswer() {
        return answer;
    }
    
    public void setAnswer(Concept answer) {
        this.answer = answer;
    }
    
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
    
    @Override
    public String toString() {
        return "FieldAnswer{" +
                "fieldAnswerId=" + fieldAnswerId +
                ", answer=" + (answer != null ? answer.getConceptId() : "null") +
                '}';
    }
}

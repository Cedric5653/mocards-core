package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

@Entity
@Table(name = "visit_type")
public class VisitType extends BaseMocardMetadata {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "visit_type_id")
    private Integer visitTypeId;
    
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    // Getters and Setters
    public Integer getVisitTypeId() { return visitTypeId; }
    public void setVisitTypeId(Integer visitTypeId) { this.visitTypeId = visitTypeId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}


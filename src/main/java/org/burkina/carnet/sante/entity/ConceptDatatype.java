package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import org.burkina.carnet.sante.entity.base.BaseMocardMetadata;

/**
 * Entité ConceptDatatype - Types de données pour les concepts MOCARD
 * TEXT, NUMERIC, CODED, BOOLEAN, DATE, DATETIME, etc.
 */
@Entity
@Table(name = "concept_datatype")
public class ConceptDatatype extends BaseMocardMetadata {
    
    public static final String TEXT = "TEXT";
    public static final String NUMERIC = "NUMERIC";
    public static final String CODED = "CODED";
    public static final String BOOLEAN = "BOOLEAN";
    public static final String DATE = "DATE";
    public static final String DATETIME = "DATETIME";
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "concept_datatype_id")
    private Integer conceptDatatypeId;
    
    @Column(name = "name", unique = true, length = 255)
    private String name;
    
    @Column(name = "hl7_abbreviation", length = 3)
    private String hl7Abbreviation;
    
    @Column(name = "description")
    private String description;
    
    // Constructors
    public ConceptDatatype() {}
    
    public ConceptDatatype(Integer conceptDatatypeId) {
        this.conceptDatatypeId = conceptDatatypeId;
    }
    
    public ConceptDatatype(String name, String hl7Abbreviation) {
        this.name = name;
        this.hl7Abbreviation = hl7Abbreviation;
    }
    
    // Getters and Setters
    public Integer getConceptDatatypeId() { return conceptDatatypeId; }
    public void setConceptDatatypeId(Integer conceptDatatypeId) { this.conceptDatatypeId = conceptDatatypeId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getHl7Abbreviation() { return hl7Abbreviation; }
    public void setHl7Abbreviation(String hl7Abbreviation) { this.hl7Abbreviation = hl7Abbreviation; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}


package org.burkina.carnet.sante.dto;

import java.time.LocalDateTime;

/**
 * DTO pour ConceptReferenceMap
 */
public class ConceptReferenceMapDTO {
    
    private Integer conceptMapId;
    private Integer conceptId;
    private String conceptName;
    private Integer conceptSourceId;
    private String conceptSourceName;
    private Integer conceptMapTypeId;
    private String conceptMapTypeName;
    private String conceptReferenceTermCode;
    private String conceptReferenceTermName;
    private String uuid;
    private LocalDateTime dateCreated;
    
    // Constructeurs
    public ConceptReferenceMapDTO() {}
    
    public ConceptReferenceMapDTO(Integer conceptMapId, Integer conceptId, 
                                  Integer conceptSourceId, Integer conceptMapTypeId,
                                  String conceptReferenceTermCode) {
        this.conceptMapId = conceptMapId;
        this.conceptId = conceptId;
        this.conceptSourceId = conceptSourceId;
        this.conceptMapTypeId = conceptMapTypeId;
        this.conceptReferenceTermCode = conceptReferenceTermCode;
    }
    
    // Getters et Setters
    public Integer getConceptMapId() {
        return conceptMapId;
    }
    
    public void setConceptMapId(Integer conceptMapId) {
        this.conceptMapId = conceptMapId;
    }
    
    public Integer getConceptId() {
        return conceptId;
    }
    
    public void setConceptId(Integer conceptId) {
        this.conceptId = conceptId;
    }
    
    public String getConceptName() {
        return conceptName;
    }
    
    public void setConceptName(String conceptName) {
        this.conceptName = conceptName;
    }
    
    public Integer getConceptSourceId() {
        return conceptSourceId;
    }
    
    public void setConceptSourceId(Integer conceptSourceId) {
        this.conceptSourceId = conceptSourceId;
    }
    
    public String getConceptSourceName() {
        return conceptSourceName;
    }
    
    public void setConceptSourceName(String conceptSourceName) {
        this.conceptSourceName = conceptSourceName;
    }
    
    public Integer getConceptMapTypeId() {
        return conceptMapTypeId;
    }
    
    public void setConceptMapTypeId(Integer conceptMapTypeId) {
        this.conceptMapTypeId = conceptMapTypeId;
    }
    
    public String getConceptMapTypeName() {
        return conceptMapTypeName;
    }
    
    public void setConceptMapTypeName(String conceptMapTypeName) {
        this.conceptMapTypeName = conceptMapTypeName;
    }
    
    public String getConceptReferenceTermCode() {
        return conceptReferenceTermCode;
    }
    
    public void setConceptReferenceTermCode(String conceptReferenceTermCode) {
        this.conceptReferenceTermCode = conceptReferenceTermCode;
    }
    
    public String getConceptReferenceTermName() {
        return conceptReferenceTermName;
    }
    
    public void setConceptReferenceTermName(String conceptReferenceTermName) {
        this.conceptReferenceTermName = conceptReferenceTermName;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
    
    public LocalDateTime getDateCreated() {
        return dateCreated;
    }
    
    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }
}

package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO pour la création d'un concept
 */
public class ConceptCreateDTO {
    
    @NotNull(message = "Le datatypeId est obligatoire")
    private Integer datatypeId;
    
    @NotNull(message = "Le conceptClassId est obligatoire")
    private Integer conceptClassId;
    
    @NotBlank(message = "Le nom du concept est obligatoire")
    @Size(min = 2, max = 255, message = "Le nom doit contenir entre 2 et 255 caractères")
    private String name;
    
    private String locale = "fr";
    
    private Boolean isSet = false;
    
    private String version;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public ConceptCreateDTO() {}
    
    // Getters and Setters
    public Integer getDatatypeId() { return datatypeId; }
    public void setDatatypeId(Integer datatypeId) { this.datatypeId = datatypeId; }
    
    public Integer getConceptClassId() { return conceptClassId; }
    public void setConceptClassId(Integer conceptClassId) { this.conceptClassId = conceptClassId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getLocale() { return locale; }
    public void setLocale(String locale) { this.locale = locale; }
    
    public Boolean getIsSet() { return isSet; }
    public void setIsSet(Boolean isSet) { this.isSet = isSet; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


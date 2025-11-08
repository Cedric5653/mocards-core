package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO pour la création d'un prescripteur
 */
public class ProviderCreateDTO {
    
    private Integer personId;
    
    @NotBlank(message = "L'identifiant est obligatoire")
    private String identifier;
    
    @NotBlank(message = "Le nom est obligatoire")
    private String name;
    
    private Integer roleId; // ID du concept (rôle)
    
    private Integer specialityId; // ID du concept (spécialité)
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public ProviderCreateDTO() {}
    
    // Getters and Setters
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }
    
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getRoleId() { return roleId; }
    public void setRoleId(Integer roleId) { this.roleId = roleId; }
    
    public Integer getSpecialityId() { return specialityId; }
    public void setSpecialityId(Integer specialityId) { this.specialityId = specialityId; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


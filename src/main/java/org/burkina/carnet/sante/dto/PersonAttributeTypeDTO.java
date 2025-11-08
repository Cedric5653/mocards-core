package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PersonAttributeTypeDTO {
    
    private Integer personAttributeTypeId;
    
    @NotBlank
    @Size(max = 50)
    private String name;
    
    @Size(max = 1000)
    private String description;
    
    @Size(max = 50)
    private String format; // TEXT, NUMBER, DATE, BOOLEAN, CUSTOM
    
    private Integer foreignKey;
    
    private Boolean searchable = false;
    
    private String editPrivilege;
    
    private String viewPrivilege;
    
    private Boolean retired = false;
    
    // Getters and Setters
    public Integer getPersonAttributeTypeId() { return personAttributeTypeId; }
    public void setPersonAttributeTypeId(Integer personAttributeTypeId) { this.personAttributeTypeId = personAttributeTypeId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    
    public Integer getForeignKey() { return foreignKey; }
    public void setForeignKey(Integer foreignKey) { this.foreignKey = foreignKey; }
    
    public Boolean getSearchable() { return searchable; }
    public void setSearchable(Boolean searchable) { this.searchable = searchable; }
    
    public String getEditPrivilege() { return editPrivilege; }
    public void setEditPrivilege(String editPrivilege) { this.editPrivilege = editPrivilege; }
    
    public String getViewPrivilege() { return viewPrivilege; }
    public void setViewPrivilege(String viewPrivilege) { this.viewPrivilege = viewPrivilege; }
    
    public Boolean getRetired() { return retired; }
    public void setRetired(Boolean retired) { this.retired = retired; }
}


package org.burkina.carnet.sante.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO pour la création d'un médicament
 */
public class DrugCreateDTO {
    
    @NotNull(message = "Le conceptId est obligatoire")
    private Integer conceptId;
    
    @NotBlank(message = "Le nom est obligatoire")
    private String name;
    
    private String fullName;
    
    private Boolean combination = false;
    
    private Integer dosageFormId; // ID du concept (forme de dosage)
    
    private String strength;
    
    private Double minimumDailyDose;
    
    private Double maximumDailyDose;
    
    private Integer doseLimitUnitsId; // ID du concept (unités de dose)
    
    private String description;
    
    private String ingredients;
    
    private String manufacturer;
    
    @NotNull(message = "Le creator est obligatoire")
    private Integer creator;
    
    // Constructors
    public DrugCreateDTO() {}
    
    // Getters and Setters
    public Integer getConceptId() { return conceptId; }
    public void setConceptId(Integer conceptId) { this.conceptId = conceptId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public Boolean getCombination() { return combination; }
    public void setCombination(Boolean combination) { this.combination = combination; }
    
    public Integer getDosageFormId() { return dosageFormId; }
    public void setDosageFormId(Integer dosageFormId) { this.dosageFormId = dosageFormId; }
    
    public String getStrength() { return strength; }
    public void setStrength(String strength) { this.strength = strength; }
    
    public Double getMinimumDailyDose() { return minimumDailyDose; }
    public void setMinimumDailyDose(Double minimumDailyDose) { this.minimumDailyDose = minimumDailyDose; }
    
    public Double getMaximumDailyDose() { return maximumDailyDose; }
    public void setMaximumDailyDose(Double maximumDailyDose) { this.maximumDailyDose = maximumDailyDose; }
    
    public Integer getDoseLimitUnitsId() { return doseLimitUnitsId; }
    public void setDoseLimitUnitsId(Integer doseLimitUnitsId) { this.doseLimitUnitsId = doseLimitUnitsId; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    
    public Integer getCreator() { return creator; }
    public void setCreator(Integer creator) { this.creator = creator; }
}


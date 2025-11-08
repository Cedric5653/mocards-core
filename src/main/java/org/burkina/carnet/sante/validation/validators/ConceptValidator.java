package org.burkina.carnet.sante.validation.validators;

import org.burkina.carnet.sante.entity.Concept;
import org.burkina.carnet.sante.validation.Errors;
import org.burkina.carnet.sante.validation.Validator;
import org.springframework.stereotype.Component;

/**
 * Validator for Concept entities.
 * Validates business rules for medical concepts.
 */
@Component
public class ConceptValidator implements Validator<Concept> {
    
    @Override
    public void validate(Concept concept, Errors errors) {
        if (concept == null) {
            errors.reject("Concept cannot be null");
            return;
        }
        
        // Validate datatype
        if (concept.getDatatype() == null) {
            errors.rejectValue("datatype", "Concept datatype is required");
        }
        
        // Validate concept class
        if (concept.getConceptClass() == null) {
            errors.rejectValue("conceptClass", "Concept class is required");
        }
        
        // Validate concept names
        if (concept.getNames() == null || concept.getNames().isEmpty()) {
            errors.rejectValue("names", "Concept must have at least one name");
        } else {
            // Check for at least one preferred name
            boolean hasPreferred = concept.getNames().stream()
                .anyMatch(name -> Boolean.TRUE.equals(name.getLocalePreferred()));
            
            if (!hasPreferred) {
                errors.rejectValue("names", "Concept must have at least one preferred name");
            }
            
            // Validate each name
            for (int i = 0; i < concept.getNames().size(); i++) {
                var name = concept.getNames().get(i);
                if (name.getName() == null || name.getName().trim().isEmpty()) {
                    errors.rejectValue("names[" + i + "].name", "Concept name cannot be empty");
                }
                if (name.getLocale() == null || name.getLocale().trim().isEmpty()) {
                    errors.rejectValue("names[" + i + "].locale", "Concept name locale is required");
                }
            }
        }
        
        // Validate concept set
        if (Boolean.TRUE.equals(concept.getIsSet())) {
            // If it's a set, it should have members
            if (concept.getConceptSets() == null || concept.getConceptSets().isEmpty()) {
                errors.rejectValue("conceptSets", 
                    "Concept marked as set should have at least one member");
            }
        }
        
        // Validate retired concept
        if (Boolean.TRUE.equals(concept.getRetired())) {
            if (concept.getRetireReason() == null || concept.getRetireReason().trim().isEmpty()) {
                errors.rejectValue("retireReason", 
                    "Retire reason is required when concept is retired");
            }
            if (concept.getRetiredBy() == null) {
                errors.rejectValue("retiredBy", 
                    "Retired by user is required when concept is retired");
            }
        }
    }
    
    @Override
    public boolean supports(Class<?> clazz) {
        return Concept.class.isAssignableFrom(clazz);
    }
}

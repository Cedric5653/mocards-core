package org.burkina.carnet.sante.validation.validators;

import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.validation.Errors;
import org.burkina.carnet.sante.validation.Validator;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * Validator for Patient entities.
 * Validates business rules for patients.
 */
@Component
public class PatientValidator implements Validator<Patient> {
    
    @Override
    public void validate(Patient patient, Errors errors) {
        if (patient == null) {
            errors.reject("Patient cannot be null");
            return;
        }
        
        // Validate patient identifier
        if (!StringUtils.hasText(patient.getPatientIdentifier())) {
            errors.rejectValue("patientIdentifier", "Patient identifier is required");
        }
        
        // Note: Person association is optional as some systems may use patient 
        // entity independently or link via patientId field reference
        
        // Validate identifiers list
        if (patient.getIdentifiers() != null && !patient.getIdentifiers().isEmpty()) {
            for (int i = 0; i < patient.getIdentifiers().size(); i++) {
                var identifier = patient.getIdentifiers().get(i);
                if (!StringUtils.hasText(identifier.getIdentifier())) {
                    errors.rejectValue("identifiers[" + i + "].identifier", 
                        "Identifier value cannot be empty");
                }
                if (identifier.getIdentifierType() == null) {
                    errors.rejectValue("identifiers[" + i + "].identifierType", 
                        "Identifier type is required");
                }
            }
        }
        
        // Validate voided patient
        if (Boolean.TRUE.equals(patient.getVoided())) {
            if (!StringUtils.hasText(patient.getVoidReason())) {
                errors.rejectValue("voidReason", "Void reason is required when patient is voided");
            }
            if (patient.getVoidedBy() == null) {
                errors.rejectValue("voidedBy", "Voided by user is required when patient is voided");
            }
        }
    }
    
    @Override
    public boolean supports(Class<?> clazz) {
        return Patient.class.isAssignableFrom(clazz);
    }
}

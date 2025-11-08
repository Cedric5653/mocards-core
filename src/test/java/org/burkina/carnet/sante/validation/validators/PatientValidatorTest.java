package org.burkina.carnet.sante.validation.validators;

import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.PatientIdentifier;
import org.burkina.carnet.sante.entity.PatientIdentifierType;
import org.burkina.carnet.sante.validation.Errors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PatientValidatorTest {
    
    private PatientValidator validator;
    
    @BeforeEach
    void setUp() {
        validator = new PatientValidator();
    }
    
    @Test
    void validate_nullPatient_shouldRejectWithGlobalError() {
        Errors errors = new Errors();
        validator.validate(null, errors);
        
        assertTrue(errors.hasErrors());
        assertFalse(errors.getGlobalErrors().isEmpty());
    }
    
    @Test
    void validate_patientWithoutIdentifier_shouldRejectIdentifier() {
        Patient patient = new Patient();
        Errors errors = new Errors();
        
        validator.validate(patient, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "patientIdentifier".equals(e.getField())));
    }
    
    @Test
    void validate_validPatient_shouldPassWithoutErrors() {
        Patient patient = new Patient();
        patient.setPatientIdentifier("PT-12345");
        patient.setPatientId(1); // Existing patient, no person required
        
        Errors errors = new Errors();
        validator.validate(patient, errors);
        
        assertFalse(errors.hasErrors());
    }
    
    @Test
    void validate_voidedPatientWithoutReason_shouldRejectVoidReason() {
        Patient patient = new Patient();
        patient.setPatientIdentifier("PT-12345");
        patient.setPatientId(1);
        patient.setVoided(true);
        // Missing void reason and voided by
        
        Errors errors = new Errors();
        validator.validate(patient, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "voidReason".equals(e.getField())));
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> "voidedBy".equals(e.getField())));
    }
    
    @Test
    void validate_patientWithEmptyIdentifierInList_shouldRejectIdentifier() {
        Patient patient = new Patient();
        patient.setPatientIdentifier("PT-12345");
        patient.setPatientId(1);
        
        PatientIdentifier identifier = new PatientIdentifier();
        identifier.setIdentifier(""); // Empty identifier
        patient.getIdentifiers().add(identifier);
        
        Errors errors = new Errors();
        validator.validate(patient, errors);
        
        assertTrue(errors.hasErrors());
        assertTrue(errors.getFieldErrors().stream()
            .anyMatch(e -> e.getField().startsWith("identifiers")));
    }
    
    @Test
    void supports_shouldReturnTrueForPatientClass() {
        assertTrue(validator.supports(Patient.class));
    }
    
    @Test
    void supports_shouldReturnFalseForOtherClasses() {
        assertFalse(validator.supports(String.class));
    }
}

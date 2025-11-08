package org.burkina.carnet.sante.validation;

import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.Person;
import org.burkina.carnet.sante.repository.PersonRepository;
import org.burkina.carnet.sante.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test to verify validators are properly integrated in services.
 */
@SpringBootTest
public class ValidationIntegrationTest {
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private PersonRepository personRepository;
    
    @Test
    void savePatient_withoutIdentifier_shouldThrowValidationException() {
        Patient patient = new Patient();
        // Missing required identifier
        
        ValidationException exception = assertThrows(ValidationException.class, () -> {
            patientService.save(patient);
        });
        
        assertNotNull(exception.getErrors());
        assertTrue(exception.getErrors().hasErrors());
    }
    
    @Test
    void savePatient_withValidData_shouldSucceed() {
        // In OpenMRS, patient_id IS person_id (strict 1-1 relationship)
        // Create a person first
        Person person = new Person();
        person.setGender("M");
        person.setBirthdate(LocalDate.of(1990, 1, 1));
        person.setCreator(1);
        person = personRepository.save(person);
        
        // Create patient with same ID as person
        Patient patient = new Patient();
        patient.setPatientId(person.getPersonId()); // Use person's ID
        patient.setPatientIdentifier("TEST-PT-" + System.currentTimeMillis());
        patient.setCreator(1);
        
        // This should not throw validation error
        Patient saved = patientService.save(patient);
        
        assertNotNull(saved);
        assertEquals(person.getPersonId(), saved.getPatientId());
    }
}

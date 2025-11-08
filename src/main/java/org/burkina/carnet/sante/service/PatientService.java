package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service de gestion des patients
 */
@Service
@Transactional
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private ValidatorService validatorService;
    
    public Patient createPatient(String patientIdentifier, Integer creator) {
        Patient patient = new Patient();
        patient.setPatientIdentifier(patientIdentifier);
        patient.setCreator(creator);
        
        return patientRepository.save(patient);
    }
    
    public Optional<Patient> findByPatientIdentifier(String patientIdentifier) {
        return patientRepository.findByPatientIdentifier(patientIdentifier);
    }
    
    public Optional<Patient> findByUuid(String uuid) {
        return patientRepository.findByUuid(uuid);
    }
    
    public Boolean existsByPatientIdentifier(String patientIdentifier) {
        return patientRepository.existsByPatientIdentifier(patientIdentifier);
    }
    
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }
    
    public Page<Patient> findAll(Pageable pageable) {
        return patientRepository.findAll(pageable);
    }
    
    public Optional<Patient> findById(Integer patientId) {
        return patientRepository.findById(patientId);
    }
    
    public Patient save(Patient patient) {
        // Validate before saving
        validatorService.validate(patient);
        return patientRepository.save(patient);
    }
}


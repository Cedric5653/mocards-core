package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.PatientIdentifier;
import org.burkina.carnet.sante.entity.PatientIdentifierType;
import org.burkina.carnet.sante.entity.Location;
import org.burkina.carnet.sante.repository.PatientIdentifierRepository;
import org.burkina.carnet.sante.repository.PatientRepository;
import org.burkina.carnet.sante.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PatientIdentifierService {
    
    @Autowired
    private PatientIdentifierRepository repository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private LocationRepository locationRepository;
    
    @Autowired
    private PatientIdentifierTypeService typeService;
    
    public PatientIdentifier save(PatientIdentifier identifier) {
        // Assurez-vous que le patient existe
        if (identifier.getPatient() != null && identifier.getPatient().getPatientId() != null) {
            Optional<Patient> patientOpt = patientRepository.findById(identifier.getPatient().getPatientId());
            if (patientOpt.isPresent()) {
                identifier.setPatient(patientOpt.get());
            }
        }
        
        // Assurez-vous que le type d'identifiant existe
        if (identifier.getIdentifierType() != null && identifier.getIdentifierType().getPatientIdentifierTypeId() != null) {
            Optional<PatientIdentifierType> typeOpt = typeService.findById(identifier.getIdentifierType().getPatientIdentifierTypeId());
            if (typeOpt.isPresent()) {
                identifier.setIdentifierType(typeOpt.get());
            }
        }
        
        // Assurez-vous que la localisation existe (si fournie)
        if (identifier.getLocation() != null && identifier.getLocation().getLocationId() != null) {
            Optional<Location> locationOpt = locationRepository.findById(identifier.getLocation().getLocationId());
            if (locationOpt.isPresent()) {
                identifier.setLocation(locationOpt.get());
            }
        }
        
        return repository.save(identifier);
    }
    
    public PatientIdentifier update(PatientIdentifier identifier) {
        return repository.save(identifier);
    }
    
    public Optional<PatientIdentifier> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<PatientIdentifier> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public Optional<PatientIdentifier> findByIdentifier(String identifier) {
        return repository.findByIdentifier(identifier);
    }
    
    public List<PatientIdentifier> findByPatientId(Integer patientId) {
        return repository.findByPatient_PatientId(patientId);
    }
    
    public List<PatientIdentifier> findActiveByPatientId(Integer patientId) {
        return repository.findByPatient_PatientIdAndVoidedFalse(patientId);
    }
    
    public Optional<PatientIdentifier> findPreferredByPatientId(Integer patientId) {
        return repository.findByPatient_PatientIdAndPreferredTrue(patientId);
    }
    
    public List<PatientIdentifier> findByTypeId(Integer typeId) {
        return repository.findByIdentifierType_PatientIdentifierTypeId(typeId);
    }
    
    public List<PatientIdentifier> findAll() {
        return repository.findAll();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public PatientIdentifier voidIdentifier(Integer id, String reason) {
        Optional<PatientIdentifier> identifierOpt = repository.findById(id);
        if (identifierOpt.isPresent()) {
            PatientIdentifier identifier = identifierOpt.get();
            identifier.setVoided(true);
            identifier.setVoidReason(reason);
            return repository.save(identifier);
        }
        return null;
    }
}


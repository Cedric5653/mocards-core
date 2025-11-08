package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Diagnosis;
import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.Encounter;
import org.burkina.carnet.sante.entity.Visit;
import org.burkina.carnet.sante.entity.Concept;
import org.burkina.carnet.sante.repository.DiagnosisRepository;
import org.burkina.carnet.sante.repository.PatientRepository;
import org.burkina.carnet.sante.repository.EncounterRepository;
import org.burkina.carnet.sante.repository.VisitRepository;
import org.burkina.carnet.sante.repository.ConceptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DiagnosisService {
    
    @Autowired
    private DiagnosisRepository repository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private VisitRepository visitRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    public Diagnosis save(Diagnosis diagnosis) {
        // Charger patient
        if (diagnosis.getPatient() != null && diagnosis.getPatient().getPatientId() != null) {
            patientRepository.findById(diagnosis.getPatient().getPatientId()).ifPresent(diagnosis::setPatient);
        }
        
        // Charger encounter
        if (diagnosis.getEncounter() != null && diagnosis.getEncounter().getEncounterId() != null) {
            encounterRepository.findById(diagnosis.getEncounter().getEncounterId()).ifPresent(diagnosis::setEncounter);
        }
        
        // Charger visit
        if (diagnosis.getVisit() != null && diagnosis.getVisit().getVisitId() != null) {
            visitRepository.findById(diagnosis.getVisit().getVisitId()).ifPresent(diagnosis::setVisit);
        }
        
        // Charger diagnosisCoded
        if (diagnosis.getDiagnosisCoded() != null && diagnosis.getDiagnosisCoded().getConceptId() != null) {
            conceptRepository.findById(diagnosis.getDiagnosisCoded().getConceptId()).ifPresent(diagnosis::setDiagnosisCoded);
        }
        
        return repository.save(diagnosis);
    }
    
    public Diagnosis update(Diagnosis diagnosis) {
        return repository.save(diagnosis);
    }
    
    public Optional<Diagnosis> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<Diagnosis> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public List<Diagnosis> findByPatientId(Integer patientId) {
        return repository.findByPatient_PatientId(patientId);
    }
    
    public List<Diagnosis> findActiveByPatientId(Integer patientId) {
        return repository.findByPatient_PatientIdAndVoidedFalse(patientId);
    }
    
    public List<Diagnosis> findByEncounterId(Integer encounterId) {
        return repository.findByEncounter_EncounterId(encounterId);
    }
    
    public List<Diagnosis> findConfirmed() {
        return repository.findByConfirmedTrue();
    }
    
    public List<Diagnosis> findPrimary() {
        return repository.findByPrimaryDiagnosisTrue();
    }
    
    public List<Diagnosis> findAll() {
        return repository.findAll();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public Diagnosis voidDiagnosis(Integer id, String reason) {
        Optional<Diagnosis> diagnosisOpt = repository.findById(id);
        if (diagnosisOpt.isPresent()) {
            Diagnosis diagnosis = diagnosisOpt.get();
            diagnosis.setVoided(true);
            diagnosis.setVoidReason(reason);
            return repository.save(diagnosis);
        }
        return null;
    }
}


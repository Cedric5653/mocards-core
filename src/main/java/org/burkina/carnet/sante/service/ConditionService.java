package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Condition;
import org.burkina.carnet.sante.entity.Patient;
import org.burkina.carnet.sante.entity.Encounter;
import org.burkina.carnet.sante.entity.Concept;
import org.burkina.carnet.sante.repository.ConditionRepository;
import org.burkina.carnet.sante.repository.PatientRepository;
import org.burkina.carnet.sante.repository.EncounterRepository;
import org.burkina.carnet.sante.repository.ConceptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ConditionService {
    
    @Autowired
    private ConditionRepository repository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    public Condition save(Condition condition) {
        // Charger patient
        if (condition.getPatient() != null && condition.getPatient().getPatientId() != null) {
            patientRepository.findById(condition.getPatient().getPatientId()).ifPresent(condition::setPatient);
        }
        
        // Charger encounter
        if (condition.getEncounter() != null && condition.getEncounter().getEncounterId() != null) {
            encounterRepository.findById(condition.getEncounter().getEncounterId()).ifPresent(condition::setEncounter);
        }
        
        // Charger conditionCoded
        if (condition.getConditionCoded() != null && condition.getConditionCoded().getConceptId() != null) {
            conceptRepository.findById(condition.getConditionCoded().getConceptId()).ifPresent(condition::setConditionCoded);
        }
        
        return repository.save(condition);
    }
    
    public Condition update(Condition condition) {
        return repository.save(condition);
    }
    
    public Optional<Condition> findById(Integer id) {
        return repository.findById(id);
    }
    
    public Optional<Condition> findByUuid(String uuid) {
        return repository.findByUuid(uuid);
    }
    
    public List<Condition> findByPatientId(Integer patientId) {
        return repository.findByPatient_PatientId(patientId);
    }
    
    public List<Condition> findActiveByPatientId(Integer patientId) {
        return repository.findByPatient_PatientIdAndVoidedFalse(patientId);
    }
    
    public List<Condition> findByEncounterId(Integer encounterId) {
        return repository.findByEncounter_EncounterId(encounterId);
    }
    
    public List<Condition> findByClinicalStatus(String clinicalStatus) {
        return repository.findByClinicalStatus(clinicalStatus);
    }
    
    public List<Condition> findActive() {
        return repository.findByVoidedFalse();
    }
    
    public List<Condition> findAll() {
        return repository.findAll();
    }
    
    public void delete(Integer id) {
        repository.deleteById(id);
    }
    
    public Condition voidCondition(Integer id, String reason) {
        Optional<Condition> conditionOpt = repository.findById(id);
        if (conditionOpt.isPresent()) {
            Condition condition = conditionOpt.get();
            condition.setVoided(true);
            condition.setVoidReason(reason);
            return repository.save(condition);
        }
        return null;
    }
}


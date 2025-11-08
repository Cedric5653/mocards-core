package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class EncounterService {
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private EncounterTypeRepository encounterTypeRepository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private LocationRepository locationRepository;
    
    @Autowired
    private ObsRepository obsRepository;
    
    public Encounter createEncounter(Integer encounterTypeId, Integer patientId, 
                                     Integer locationId, Integer creator) {
        // Charger les entités liées
        EncounterType encounterType = encounterTypeRepository.findById(encounterTypeId)
            .orElseThrow(() -> new RuntimeException("EncounterType not found"));
        
        Patient patient = patientRepository.findById(patientId)
            .orElseThrow(() -> new RuntimeException("Patient not found"));
        
        Location location = locationId != null ? 
            locationRepository.findById(locationId).orElse(null) : null;
        
        Encounter encounter = new Encounter();
        encounter.setEncounterType(encounterType);
        encounter.setPatient(patient);
        encounter.setLocation(location);
        encounter.setEncounterDatetime(LocalDateTime.now());
        encounter.setCreator(creator);
        
        return encounterRepository.save(encounter);
    }
    
    public Optional<Encounter> findByUuid(String uuid) {
        return encounterRepository.findByUuid(uuid);
    }
    
    public List<Encounter> findByPatientId(Integer patientId) {
        return encounterRepository.findByPatient_PatientId(patientId);
    }
    
    public List<Encounter> findAll() {
        return encounterRepository.findAll();
    }
    
    public Optional<Encounter> findById(Integer encounterId) {
        return encounterRepository.findById(encounterId);
    }
    
    public Encounter save(Encounter encounter) {
        if (encounter.getEncounterId() == null) {
            // Nouvelle rencontre
            if (encounter.getUuid() == null) {
                encounter.setUuid(UUID.randomUUID().toString());
            }
            if (encounter.getEncounterDatetime() == null) {
                encounter.setEncounterDatetime(LocalDateTime.now());
            }
        } else {
            // Modification
            encounter.setDateChanged(LocalDateTime.now());
        }
        return encounterRepository.save(encounter);
    }
    
    /**
     * Crée une rencontre avec ses observations
     */
    public Encounter createEncounterWithObs(Encounter encounter, List<Obs> obsList) {
        // Sauvegarder la rencontre d'abord
        Encounter savedEncounter = save(encounter);
        
        // Sauvegarder les observations
        if (obsList != null && !obsList.isEmpty()) {
            for (Obs obs : obsList) {
                obs.setEncounter(savedEncounter);
                obs.setPerson(encounter.getPatient().getPerson());
                if (obs.getUuid() == null) {
                    obs.setUuid(UUID.randomUUID().toString());
                }
                if (obs.getObsDatetime() == null) {
                    obs.setObsDatetime(savedEncounter.getEncounterDatetime());
                }
                obsRepository.save(obs);
            }
        }
        
        return savedEncounter;
    }
    
    // Obs methods
    @Transactional(readOnly = true)
    public List<Obs> getEncounterObs(Integer encounterId) {
        return obsRepository.findByEncounterEncounterId(encounterId);
    }
    
    @Transactional(readOnly = true)
    public Optional<Obs> findObsById(Integer obsId) {
        return obsRepository.findById(obsId);
    }
    
    @Transactional(readOnly = true)
    public List<Obs> getObsGroupMembers(Integer obsGroupId) {
        return obsRepository.findByObsGroupObsId(obsGroupId);
    }
    
    /**
     * Met à jour une observation
     */
    public Obs updateObs(Obs obs) {
        if (obs.getObsId() == null) {
            throw new IllegalArgumentException("Obs ID is required for update");
        }
        return obsRepository.save(obs);
    }
    
    // VOID (soft delete)
    public Encounter voidEncounter(Integer encounterId, String voidReason) {
        Optional<Encounter> encounterOpt = encounterRepository.findById(encounterId);
        if (encounterOpt.isEmpty()) {
            throw new IllegalArgumentException("Encounter not found: " + encounterId);
        }
        
        Encounter encounter = encounterOpt.get();
        encounter.setVoided(true);
        encounter.setVoidReason(voidReason);
        encounter.setDateVoided(LocalDateTime.now());
        encounter.setVoidedBy(1); // TODO: Get from security context
        
        // Voider aussi les obs de cette rencontre
        List<Obs> obsList = obsRepository.findByEncounterEncounterId(encounterId);
        for (Obs obs : obsList) {
            obs.setVoided(true);
            obs.setVoidReason("Encounter voided: " + voidReason);
            obs.setDateVoided(LocalDateTime.now());
            obs.setVoidedBy(1);
            obsRepository.save(obs);
        }
        
        return encounterRepository.save(encounter);
    }
    
    public Encounter unvoidEncounter(Integer encounterId) {
        Optional<Encounter> encounterOpt = encounterRepository.findById(encounterId);
        if (encounterOpt.isEmpty()) {
            throw new IllegalArgumentException("Encounter not found: " + encounterId);
        }
        
        Encounter encounter = encounterOpt.get();
        encounter.setVoided(false);
        encounter.setVoidReason(null);
        encounter.setDateVoided(null);
        encounter.setVoidedBy(null);
        
        // Unvoider aussi les obs
        List<Obs> obsList = obsRepository.findByEncounterEncounterId(encounterId);
        for (Obs obs : obsList) {
            obs.setVoided(false);
            obs.setVoidReason(null);
            obs.setDateVoided(null);
            obs.setVoidedBy(null);
            obsRepository.save(obs);
        }
        
        return encounterRepository.save(encounter);
    }
    
    /**
     * Voide une observation
     */
    public Obs voidObs(Integer obsId, String voidReason) {
        Optional<Obs> obsOpt = obsRepository.findById(obsId);
        if (obsOpt.isEmpty()) {
            throw new IllegalArgumentException("Obs not found: " + obsId);
        }
        
        Obs obs = obsOpt.get();
        obs.setVoided(true);
        obs.setVoidReason(voidReason);
        obs.setDateVoided(LocalDateTime.now());
        obs.setVoidedBy(1); // TODO: Get from security context
        
        return obsRepository.save(obs);
    }
}


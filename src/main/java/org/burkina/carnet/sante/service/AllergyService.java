package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.dto.AllergyCreateDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service de gestion des allergies
 */
@Service
@Transactional
public class AllergyService {
    
    @Autowired
    private AllergyRepository allergyRepository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    /**
     * Crée une nouvelle allergie
     */
    public Allergy createAllergy(AllergyCreateDTO dto) {
        // Charger les entités liées
        Patient patient = patientRepository.findById(dto.getPatientId())
            .orElseThrow(() -> new RuntimeException("Patient not found: " + dto.getPatientId()));
        
        Concept allergen = conceptRepository.findById(dto.getAllergenConceptId())
            .orElseThrow(() -> new RuntimeException("Allergen not found: " + dto.getAllergenConceptId()));
        
        Encounter encounter = null;
        if (dto.getEncounterId() != null) {
            encounter = encounterRepository.findById(dto.getEncounterId())
                .orElseThrow(() -> new RuntimeException("Encounter not found: " + dto.getEncounterId()));
        }
        
        Concept severity = null;
        if (dto.getSeverityConceptId() != null) {
            severity = conceptRepository.findById(dto.getSeverityConceptId())
                .orElseThrow(() -> new RuntimeException("Severity not found: " + dto.getSeverityConceptId()));
        }
        
        Concept allergenType = null;
        if (dto.getAllergenTypeConceptId() != null) {
            allergenType = conceptRepository.findById(dto.getAllergenTypeConceptId())
                .orElseThrow(() -> new RuntimeException("Allergen type not found: " + dto.getAllergenTypeConceptId()));
        }
        
        Concept reaction = null;
        if (dto.getReactionConceptId() != null) {
            reaction = conceptRepository.findById(dto.getReactionConceptId())
                .orElseThrow(() -> new RuntimeException("Reaction not found: " + dto.getReactionConceptId()));
        }
        
        // Créer l'allergie
        Allergy allergy = new Allergy();
        allergy.setPatient(patient);
        allergy.setAllergen(allergen);
        allergy.setEncounter(encounter);
        allergy.setSeverity(severity);
        allergy.setAllergenType(allergenType);
        allergy.setReaction(reaction);
        allergy.setReactionNonCoded(dto.getReactionNonCoded());
        allergy.setComments(dto.getComments());
        allergy.setDateOnset(dto.getDateOnset());
        allergy.setCreator(dto.getCreator());
        allergy.setDateCreated(LocalDateTime.now());
        
        return allergyRepository.save(allergy);
    }
    
    public Optional<Allergy> findById(Integer allergyId) {
        return allergyRepository.findById(allergyId);
    }
    
    public Optional<Allergy> findByUuid(String uuid) {
        return allergyRepository.findByUuid(uuid);
    }
    
    public List<Allergy> findByPatientId(Integer patientId, boolean includeVoided) {
        if (includeVoided) {
            return allergyRepository.findByPatientPatientId(patientId);
        } else {
            return allergyRepository.findByPatientPatientIdAndVoidedFalse(patientId);
        }
    }
    
    public Page<Allergy> findAll(Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return allergyRepository.findAll(pageable);
        } else {
            return allergyRepository.findByVoidedFalse(pageable);
        }
    }
    
    public Page<Allergy> findByPatientId(Integer patientId, Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return allergyRepository.findAll(pageable);
        } else {
            return allergyRepository.findByPatientPatientIdAndVoidedFalse(patientId, pageable);
        }
    }
    
    public List<Allergy> findByAllergenConceptId(Integer allergenConceptId) {
        return allergyRepository.findByAllergenConceptId(allergenConceptId);
    }
    
    public List<Allergy> findBySeverityConceptId(Integer severityConceptId) {
        return allergyRepository.findBySeverityConceptId(severityConceptId);
    }
    
    public void voidAllergy(Integer allergyId, Integer voidedBy, String reason) {
        Allergy allergy = allergyRepository.findById(allergyId)
            .orElseThrow(() -> new RuntimeException("Allergy not found: " + allergyId));
        
        allergy.setVoided(true);
        allergy.setVoidedBy(voidedBy);
        allergy.setDateVoided(LocalDateTime.now());
        allergy.setVoidReason(reason);
        
        allergyRepository.save(allergy);
    }
    
    public Allergy save(Allergy allergy) {
        return allergyRepository.save(allergy);
    }
}


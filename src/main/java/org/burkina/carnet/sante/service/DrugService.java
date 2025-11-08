package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.dto.DrugCreateDTO;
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
 * Service de gestion des médicaments
 */
@Service
@Transactional
public class DrugService {
    
    @Autowired
    private DrugRepository drugRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    /**
     * Crée un nouveau médicament
     */
    public Drug createDrug(DrugCreateDTO dto) {
        // Vérifier que le nom est unique
        if (drugRepository.findByName(dto.getName()).isPresent()) {
            throw new RuntimeException("Un médicament avec ce nom existe déjà: " + dto.getName());
        }
        
        // Charger les entités liées
        Concept concept = conceptRepository.findById(dto.getConceptId())
            .orElseThrow(() -> new RuntimeException("Concept not found: " + dto.getConceptId()));
        
        Concept dosageForm = null;
        if (dto.getDosageFormId() != null) {
            dosageForm = conceptRepository.findById(dto.getDosageFormId())
                .orElseThrow(() -> new RuntimeException("Dosage form not found: " + dto.getDosageFormId()));
        }
        
        Concept doseLimitUnits = null;
        if (dto.getDoseLimitUnitsId() != null) {
            doseLimitUnits = conceptRepository.findById(dto.getDoseLimitUnitsId())
                .orElseThrow(() -> new RuntimeException("Dose limit units not found: " + dto.getDoseLimitUnitsId()));
        }
        
        // Créer le médicament
        Drug drug = new Drug();
        drug.setConcept(concept);
        drug.setName(dto.getName());
        drug.setFullName(dto.getFullName() != null ? dto.getFullName() : dto.getName());
        drug.setCombination(dto.getCombination() != null ? dto.getCombination() : false);
        drug.setDosageForm(dosageForm);
        drug.setStrength(dto.getStrength());
        drug.setMinimumDailyDose(dto.getMinimumDailyDose());
        drug.setMaximumDailyDose(dto.getMaximumDailyDose());
        drug.setDoseLimitUnits(doseLimitUnits);
        drug.setDescription(dto.getDescription());
        drug.setIngredients(dto.getIngredients());
        drug.setManufacturer(dto.getManufacturer());
        drug.setCreator(dto.getCreator());
        drug.setDateCreated(LocalDateTime.now());
        
        return drugRepository.save(drug);
    }
    
    public Optional<Drug> findById(Integer drugId) {
        return drugRepository.findById(drugId);
    }
    
    public Optional<Drug> findByUuid(String uuid) {
        return drugRepository.findByUuid(uuid);
    }
    
    public Optional<Drug> findByName(String name) {
        return drugRepository.findByName(name);
    }
    
    public Page<Drug> findAll(Pageable pageable, boolean includeRetired) {
        if (includeRetired) {
            return drugRepository.findAll(pageable);
        } else {
            return drugRepository.findByRetiredFalse(pageable);
        }
    }
    
    public Page<Drug> findByCombination(Boolean combination, Pageable pageable, boolean includeRetired) {
        if (includeRetired) {
            return drugRepository.findAll(pageable);
        } else {
            return drugRepository.findByCombinationAndRetiredFalse(combination, pageable);
        }
    }
    
    public Page<Drug> findByConceptId(Integer conceptId, Pageable pageable, boolean includeRetired) {
        if (includeRetired) {
            return drugRepository.findAll(pageable);
        } else {
            return drugRepository.findByConceptConceptIdAndRetiredFalse(conceptId, pageable);
        }
    }
    
    public List<Drug> searchByName(String name, boolean includeRetired) {
        return drugRepository.findByNameContainingIgnoreCaseAndRetiredFalse(name);
    }
    
    public void retireDrug(Integer drugId, Integer retiredBy, String reason) {
        Drug drug = drugRepository.findById(drugId)
            .orElseThrow(() -> new RuntimeException("Drug not found: " + drugId));
        
        drug.setRetired(true);
        drug.setRetiredBy(retiredBy);
        drug.setDateRetired(LocalDateTime.now());
        drug.setRetireReason(reason);
        
        drugRepository.save(drug);
    }
    
    public Drug save(Drug drug) {
        return drugRepository.save(drug);
    }
}


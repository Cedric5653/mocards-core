package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.dto.ObsCreateDTO;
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
 * Service de gestion des observations médicales
 */
@Service
@Transactional
public class ObsService {
    
    @Autowired
    private ObsRepository obsRepository;
    
    @Autowired
    private PersonRepository personRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    @Autowired
    private EncounterRepository encounterRepository;
    
    @Autowired
    private LocationRepository locationRepository;
    
    /**
     * Crée une nouvelle observation
     */
    public Obs createObs(ObsCreateDTO dto) {
        // Charger les entités liées
        Person person = personRepository.findById(dto.getPersonId())
            .orElseThrow(() -> new RuntimeException("Person not found: " + dto.getPersonId()));
        
        Concept concept = conceptRepository.findById(dto.getConceptId())
            .orElseThrow(() -> new RuntimeException("Concept not found: " + dto.getConceptId()));
        
        Encounter encounter = null;
        if (dto.getEncounterId() != null) {
            encounter = encounterRepository.findById(dto.getEncounterId())
                .orElseThrow(() -> new RuntimeException("Encounter not found: " + dto.getEncounterId()));
        }
        
        Location location = null;
        if (dto.getLocationId() != null) {
            location = locationRepository.findById(dto.getLocationId())
                .orElseThrow(() -> new RuntimeException("Location not found: " + dto.getLocationId()));
        }
        
        Obs obsGroup = null;
        if (dto.getObsGroupId() != null) {
            obsGroup = obsRepository.findById(dto.getObsGroupId())
                .orElseThrow(() -> new RuntimeException("ObsGroup not found: " + dto.getObsGroupId()));
        }
        
        // Créer l'observation
        Obs obs = new Obs();
        obs.setPerson(person);
        obs.setConcept(concept);
        obs.setEncounter(encounter);
        obs.setLocation(location);
        obs.setObsGroup(obsGroup);
        
        // Définir la valeur selon le datatype du concept
        String datatype = concept.getDatatype() != null ? concept.getDatatype().getName() : "TEXT";
        
        switch (datatype) {
            case "TEXT":
                obs.setValueText(dto.getValueText());
                break;
            case "NUMERIC":
                obs.setValueNumeric(dto.getValueNumeric());
                break;
            case "CODED":
                if (dto.getValueCodedId() != null) {
                    Concept valueConcept = conceptRepository.findById(dto.getValueCodedId())
                        .orElseThrow(() -> new RuntimeException("Value Concept not found: " + dto.getValueCodedId()));
                    obs.setValueCoded(valueConcept);
                }
                break;
            case "BOOLEAN":
                obs.setValueBoolean(dto.getValueBoolean());
                break;
            case "DATE":
            case "DATETIME":
                obs.setValueDatetime(dto.getValueDatetime() != null ? dto.getValueDatetime() : LocalDateTime.now());
                break;
        }
        
        obs.setValueModifier(dto.getValueModifier());
        obs.setObsDatetime(dto.getObsDatetime() != null ? dto.getObsDatetime() : LocalDateTime.now());
        obs.setAccessionNumber(dto.getAccessionNumber());
        obs.setComment(dto.getComment());
        obs.setCreator(dto.getCreator());
        obs.setDateCreated(LocalDateTime.now());
        
        return obsRepository.save(obs);
    }
    
    public Optional<Obs> findById(Integer obsId) {
        return obsRepository.findById(obsId);
    }
    
    public Optional<Obs> findByUuid(String uuid) {
        return obsRepository.findByUuid(uuid);
    }
    
    public Page<Obs> findAll(Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return obsRepository.findAll(pageable);
        } else {
            return obsRepository.findByVoidedFalse(pageable);
        }
    }
    
    public Page<Obs> findByPersonId(Integer personId, Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return obsRepository.findAll(pageable);
        } else {
            return obsRepository.findByPersonPersonIdAndVoidedFalse(personId, pageable);
        }
    }
    
    public Page<Obs> findByConceptId(Integer conceptId, Pageable pageable, boolean includeVoided) {
        if (includeVoided) {
            return obsRepository.findAll(pageable);
        } else {
            return obsRepository.findByConceptConceptIdAndVoidedFalse(conceptId, pageable);
        }
    }
    
    public List<Obs> findByEncounterId(Integer encounterId) {
        return obsRepository.findByEncounterEncounterId(encounterId);
    }
    
    public List<Obs> findGroupMembers(Integer obsGroupId) {
        return obsRepository.findByObsGroupObsId(obsGroupId);
    }
    
    public void voidObs(Integer obsId, Integer voidedBy, String reason) {
        Obs obs = obsRepository.findById(obsId)
            .orElseThrow(() -> new RuntimeException("Obs not found: " + obsId));
        
        obs.setVoided(true);
        obs.setVoidedBy(voidedBy);
        obs.setDateVoided(LocalDateTime.now());
        obs.setVoidReason(reason);
        
        obsRepository.save(obs);
    }
    
    public Obs save(Obs obs) {
        return obsRepository.save(obs);
    }
}


package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.dto.ProviderCreateDTO;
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
 * Service de gestion des prescripteurs/médecins
 */
@Service
@Transactional
public class ProviderService {
    
    @Autowired
    private ProviderRepository providerRepository;
    
    @Autowired
    private PersonRepository personRepository;
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    /**
     * Crée un nouveau prescripteur
     */
    public Provider createProvider(ProviderCreateDTO dto) {
        // Vérifier que l'identifiant est unique
        if (providerRepository.findByIdentifier(dto.getIdentifier()).isPresent()) {
            throw new RuntimeException("Un prescripteur avec cet identifiant existe déjà: " + dto.getIdentifier());
        }
        
        // Charger les entités liées
        Person person = null;
        if (dto.getPersonId() != null) {
            person = personRepository.findById(dto.getPersonId())
                .orElseThrow(() -> new RuntimeException("Person not found: " + dto.getPersonId()));
        }
        
        Concept role = null;
        if (dto.getRoleId() != null) {
            role = conceptRepository.findById(dto.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role concept not found: " + dto.getRoleId()));
        }
        
        Concept speciality = null;
        if (dto.getSpecialityId() != null) {
            speciality = conceptRepository.findById(dto.getSpecialityId())
                .orElseThrow(() -> new RuntimeException("Speciality concept not found: " + dto.getSpecialityId()));
        }
        
        // Créer le prescripteur
        Provider provider = new Provider();
        provider.setPerson(person);
        provider.setIdentifier(dto.getIdentifier());
        provider.setName(dto.getName());
        provider.setRole(role);
        provider.setSpeciality(speciality);
        provider.setCreator(dto.getCreator());
        provider.setDateCreated(LocalDateTime.now());
        
        return providerRepository.save(provider);
    }
    
    public Optional<Provider> findById(Integer providerId) {
        return providerRepository.findById(providerId);
    }
    
    public Optional<Provider> findByUuid(String uuid) {
        return providerRepository.findByUuid(uuid);
    }
    
    public Optional<Provider> findByIdentifier(String identifier) {
        return providerRepository.findByIdentifier(identifier);
    }
    
    public Page<Provider> findAll(Pageable pageable, boolean includeRetired) {
        if (includeRetired) {
            return providerRepository.findAll(pageable);
        } else {
            return providerRepository.findByRetiredFalse(pageable);
        }
    }
    
    public Page<Provider> findByRoleId(Integer roleId, Pageable pageable, boolean includeRetired) {
        if (includeRetired) {
            return providerRepository.findAll(pageable);
        } else {
            return providerRepository.findByRole_ConceptIdAndRetiredFalse(roleId, pageable);
        }
    }
    
    public Page<Provider> findBySpecialityId(Integer specialityId, Pageable pageable, boolean includeRetired) {
        if (includeRetired) {
            return providerRepository.findAll(pageable);
        } else {
            return providerRepository.findBySpeciality_ConceptIdAndRetiredFalse(specialityId, pageable);
        }
    }
    
    public List<Provider> findByPersonId(Integer personId) {
        return providerRepository.findByPersonPersonId(personId);
    }
    
    public void retireProvider(Integer providerId, Integer retiredBy, String reason) {
        Provider provider = providerRepository.findById(providerId)
            .orElseThrow(() -> new RuntimeException("Provider not found: " + providerId));
        
        provider.setRetired(true);
        provider.setRetiredBy(retiredBy);
        provider.setDateRetired(LocalDateTime.now());
        provider.setRetireReason(reason);
        
        providerRepository.save(provider);
    }
    
    public Provider save(Provider provider) {
        return providerRepository.save(provider);
    }
}


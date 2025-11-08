package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.ConceptMapType;
import org.burkina.carnet.sante.repository.ConceptMapTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service pour la gestion des types de mapping de concepts
 */
@Service
@Transactional
public class ConceptMapTypeService {
    
    private final ConceptMapTypeRepository conceptMapTypeRepository;
    
    @Autowired
    public ConceptMapTypeService(ConceptMapTypeRepository conceptMapTypeRepository) {
        this.conceptMapTypeRepository = conceptMapTypeRepository;
    }
    
    /**
     * Crée ou met à jour un type de mapping
     */
    public ConceptMapType save(ConceptMapType conceptMapType) {
        return conceptMapTypeRepository.save(conceptMapType);
    }
    
    /**
     * Trouve un type de mapping par ID
     */
    @Transactional(readOnly = true)
    public Optional<ConceptMapType> findById(Integer id) {
        return conceptMapTypeRepository.findById(id);
    }
    
    /**
     * Trouve un type de mapping par nom
     */
    @Transactional(readOnly = true)
    public Optional<ConceptMapType> findByName(String name) {
        return conceptMapTypeRepository.findByName(name);
    }
    
    /**
     * Trouve tous les types de mapping non retirés
     */
    @Transactional(readOnly = true)
    public List<ConceptMapType> findAllActive() {
        return conceptMapTypeRepository.findByRetiredFalse();
    }
    
    /**
     * Trouve tous les types de mapping visibles
     */
    @Transactional(readOnly = true)
    public List<ConceptMapType> findAllVisible() {
        return conceptMapTypeRepository.findByIsHiddenFalseAndRetiredFalse();
    }
    
    /**
     * Trouve par UUID
     */
    @Transactional(readOnly = true)
    public Optional<ConceptMapType> findByUuid(String uuid) {
        return conceptMapTypeRepository.findByUuid(uuid);
    }
    
    /**
     * Retire (soft delete) un type de mapping
     */
    public ConceptMapType retire(Integer id, String reason) {
        ConceptMapType mapType = conceptMapTypeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("ConceptMapType not found with id: " + id));
        
        mapType.setRetired(true);
        mapType.setRetireReason(reason);
        
        return conceptMapTypeRepository.save(mapType);
    }
    
    /**
     * Supprime définitivement un type de mapping
     */
    public void delete(Integer id) {
        conceptMapTypeRepository.deleteById(id);
    }
}

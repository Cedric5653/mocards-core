package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.Concept;
import org.burkina.carnet.sante.entity.ConceptMapType;
import org.burkina.carnet.sante.entity.ConceptReferenceMap;
import org.burkina.carnet.sante.entity.ConceptSource;
import org.burkina.carnet.sante.repository.ConceptReferenceMapRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service pour la gestion des mappings de concepts vers terminologies externes
 */
@Service
@Transactional
public class ConceptReferenceMapService {
    
    private final ConceptReferenceMapRepository conceptReferenceMapRepository;
    
    @Autowired
    public ConceptReferenceMapService(ConceptReferenceMapRepository conceptReferenceMapRepository) {
        this.conceptReferenceMapRepository = conceptReferenceMapRepository;
    }
    
    /**
     * Crée ou met à jour un mapping de concept
     */
    public ConceptReferenceMap save(ConceptReferenceMap conceptReferenceMap) {
        return conceptReferenceMapRepository.save(conceptReferenceMap);
    }
    
    /**
     * Crée un nouveau mapping
     */
    public ConceptReferenceMap createMapping(Concept concept, ConceptSource source, 
                                             ConceptMapType mapType, String code, String name) {
        ConceptReferenceMap mapping = new ConceptReferenceMap(concept, source, mapType, code);
        mapping.setConceptReferenceTermName(name);
        return conceptReferenceMapRepository.save(mapping);
    }
    
    /**
     * Trouve un mapping par ID
     */
    @Transactional(readOnly = true)
    public Optional<ConceptReferenceMap> findById(Integer id) {
        return conceptReferenceMapRepository.findById(id);
    }
    
    /**
     * Trouve tous les mappings pour un concept
     */
    @Transactional(readOnly = true)
    public List<ConceptReferenceMap> findByConceptId(Integer conceptId) {
        return conceptReferenceMapRepository.findByConceptConceptId(conceptId);
    }
    
    /**
     * Trouve tous les mappings pour une source
     */
    @Transactional(readOnly = true)
    public List<ConceptReferenceMap> findBySourceId(Integer sourceId) {
        return conceptReferenceMapRepository.findByConceptSourceConceptSourceId(sourceId);
    }
    
    /**
     * Trouve un mapping spécifique par concept, source et code
     */
    @Transactional(readOnly = true)
    public Optional<ConceptReferenceMap> findByConceptAndSourceAndCode(Integer conceptId, 
                                                                       Integer sourceId, 
                                                                       String code) {
        return conceptReferenceMapRepository.findByConceptAndSourceAndCode(conceptId, sourceId, code);
    }
    
    /**
     * Trouve tous les mappings d'un type donné pour un concept
     */
    @Transactional(readOnly = true)
    public List<ConceptReferenceMap> findByConceptAndMapType(Integer conceptId, Integer mapTypeId) {
        return conceptReferenceMapRepository.findByConceptAndMapType(conceptId, mapTypeId);
    }
    
    /**
     * Recherche des concepts par code dans une source externe
     * Utile pour recherche inverse (ex: trouver concept par code ICD-10)
     */
    @Transactional(readOnly = true)
    public List<ConceptReferenceMap> findBySourceNameAndCode(String sourceName, String code) {
        return conceptReferenceMapRepository.findBySourceNameAndCode(sourceName, code);
    }
    
    /**
     * Trouve par UUID
     */
    @Transactional(readOnly = true)
    public Optional<ConceptReferenceMap> findByUuid(String uuid) {
        return conceptReferenceMapRepository.findByUuid(uuid);
    }
    
    /**
     * Supprime un mapping
     */
    public void delete(Integer id) {
        conceptReferenceMapRepository.deleteById(id);
    }
    
    /**
     * Supprime tous les mappings d'un concept
     */
    public void deleteByConceptId(Integer conceptId) {
        List<ConceptReferenceMap> mappings = findByConceptId(conceptId);
        conceptReferenceMapRepository.deleteAll(mappings);
    }
}

package org.burkina.carnet.sante.service;

import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service de gestion des concepts - Dictionnaire médical universel
 */
@Service
@Transactional
public class ConceptService {
    
    @Autowired
    private ConceptRepository conceptRepository;
    
    @Autowired
    private ConceptDatatypeRepository datatypeRepository;
    
    @Autowired
    private ConceptClassRepository conceptClassRepository;
    
    @Autowired
    private ConceptNameRepository conceptNameRepository;
    
    @Autowired
    private ConceptAnswerRepository conceptAnswerRepository;
    
    @Autowired
    private ValidatorService validatorService;
    
    @Autowired
    private ConceptReferenceMapRepository conceptReferenceMapRepository;
    
    public Concept createConcept(Integer datatypeId, Integer conceptClassId, String name, 
                                 String locale, Integer creator) {
        // Charger les entités liées
        ConceptDatatype datatype = datatypeRepository.findById(datatypeId)
            .orElseThrow(() -> new RuntimeException("ConceptDatatype not found: " + datatypeId));
        
        ConceptClass conceptClass = conceptClassRepository.findById(conceptClassId)
            .orElseThrow(() -> new RuntimeException("ConceptClass not found: " + conceptClassId));
        
        // Créer le concept
        Concept concept = new Concept();
        concept.setDatatype(datatype);
        concept.setConceptClass(conceptClass);
        concept.setIsSet(false);
        concept.setCreator(creator);
        
        concept = conceptRepository.save(concept);
        
        // Ajouter le nom principal
        ConceptName conceptName = new ConceptName(name, locale);
        conceptName.setConcept(concept);
        conceptName.setLocalePreferred(true);
        conceptName.setConceptNameType(ConceptName.FULLY_SPECIFIED);
        conceptName.setCreator(creator);
        concept.addName(conceptName);
        conceptNameRepository.save(conceptName);
        
        return concept;
    }
    
    public Optional<Concept> findByUuid(String uuid) {
        return conceptRepository.findByUuid(uuid);
    }
    
    public Optional<Concept> findById(Integer conceptId) {
        return conceptRepository.findById(conceptId);
    }
    
    public Page<Concept> findAll(Pageable pageable) {
        return conceptRepository.findAll(pageable);
    }
    
    public Page<Concept> findActiveConcepts(Pageable pageable) {
        return conceptRepository.findByRetiredFalse(pageable);
    }
    
    public List<Concept> findAll() {
        return conceptRepository.findAll();
    }
    
    public Concept save(Concept concept) {
        // Validate before saving
        validatorService.validate(concept);
        return conceptRepository.save(concept);
    }
    
    // Méthode pour ajouter une réponse à un concept
    public ConceptAnswer addAnswer(Integer conceptId, Integer answerConceptId, Double sortWeight) {
        Concept concept = conceptRepository.findById(conceptId)
            .orElseThrow(() -> new RuntimeException("Concept not found: " + conceptId));
        
        Concept answerConcept = conceptRepository.findById(answerConceptId)
            .orElseThrow(() -> new RuntimeException("Answer Concept not found: " + answerConceptId));
        
        ConceptAnswer conceptAnswer = new ConceptAnswer(concept, answerConcept);
        conceptAnswer.setSortWeight(sortWeight != null ? sortWeight : 0.0);
        conceptAnswer.setCreator(1);
        
        return conceptAnswerRepository.save(conceptAnswer);
    }
    
    // Méthode pour ajouter un nom supplémentaire
    public ConceptName addName(Integer conceptId, String name, String locale, String type) {
        Concept concept = conceptRepository.findById(conceptId)
            .orElseThrow(() -> new RuntimeException("Concept not found: " + conceptId));
        
        ConceptName conceptName = new ConceptName(name, locale);
        conceptName.setConcept(concept);
        conceptName.setConceptNameType(type != null ? type : ConceptName.FULLY_SPECIFIED);
        conceptName.setLocalePreferred(false);
        conceptName.setCreator(1);
        
        return conceptNameRepository.save(conceptName);
    }
    
    public List<ConceptAnswer> getAnswers(Integer conceptId) {
        return conceptAnswerRepository.findByConceptConceptId(conceptId);
    }
    
    public List<ConceptName> getNames(Integer conceptId, String locale) {
        if (locale != null) {
            return conceptNameRepository.findByConceptConceptIdAndLocale(conceptId, locale);
        }
        return conceptNameRepository.findByConceptConceptId(conceptId);
    }
    
    // ========== MÉTHODES DE RECHERCHE AVANCÉE ==========
    
    /**
     * Recherche des concepts par nom (recherche partielle)
     */
    @Transactional(readOnly = true)
    public List<Concept> searchByName(String searchTerm) {
        return conceptRepository.searchByName(searchTerm);
    }
    
    /**
     * Recherche des concepts par nom et datatype
     */
    @Transactional(readOnly = true)
    public List<Concept> searchByNameAndDatatype(String searchTerm, Integer datatypeId) {
        return conceptRepository.searchByNameAndDatatype(searchTerm, datatypeId);
    }
    
    /**
     * Recherche des concepts par classe
     */
    @Transactional(readOnly = true)
    public List<Concept> findByConceptClass(Integer classId) {
        return conceptRepository.findByConceptClassConceptClassId(classId);
    }
    
    /**
     * Recherche des concepts par datatype
     */
    @Transactional(readOnly = true)
    public List<Concept> findByDatatype(Integer datatypeId) {
        return conceptRepository.findByDatatypeConceptDatatypeId(datatypeId);
    }
    
    /**
     * Trouve tous les concept sets (concepts qui sont des sets)
     */
    @Transactional(readOnly = true)
    public List<Concept> findAllConceptSets() {
        return conceptRepository.findByIsSetTrue();
    }
    
    /**
     * Recherche de concept par mapping externe (ex: code ICD-10)
     * Permet de retrouver un concept interne à partir d'un code externe
     */
    @Transactional(readOnly = true)
    public List<Concept> findByExternalMapping(String sourceName, String code) {
        List<ConceptReferenceMap> mappings = 
            conceptReferenceMapRepository.findBySourceNameAndCode(sourceName, code);
        
        return mappings.stream()
            .map(ConceptReferenceMap::getConcept)
            .distinct()
            .toList();
    }
    
    /**
     * Obtient tous les mappings d'un concept
     */
    @Transactional(readOnly = true)
    public List<ConceptReferenceMap> getConceptMappings(Integer conceptId) {
        return conceptReferenceMapRepository.findByConceptConceptId(conceptId);
    }
    
    /**
     * Ajoute un mapping vers une terminologie externe
     */
    public ConceptReferenceMap addMapping(Integer conceptId, Integer sourceId, 
                                          Integer mapTypeId, String code, String name) {
        Concept concept = conceptRepository.findById(conceptId)
            .orElseThrow(() -> new RuntimeException("Concept not found: " + conceptId));
        
        ConceptReferenceMap mapping = new ConceptReferenceMap();
        mapping.setConcept(concept);
        mapping.setConceptReferenceTermCode(code);
        mapping.setConceptReferenceTermName(name);
        mapping.setCreator(1); // TODO: Get from security context
        
        return conceptReferenceMapRepository.save(mapping);
    }
}


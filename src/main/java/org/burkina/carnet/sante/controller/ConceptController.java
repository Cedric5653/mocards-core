package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ConceptAnswerCreateDTO;
import org.burkina.carnet.sante.dto.ConceptCreateDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.ConceptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour la gestion des concepts (dictionnaire médical)
 */
@RestController
@RequestMapping("/api/concepts")
public class ConceptController {
    
    @Autowired
    private ConceptService conceptService;
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllConcepts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ? 
            PageRequest.of(page, size, Sort.by(sortBy)) : 
            PageRequest.of(page, size);
        
        Page<Concept> conceptPage = includeRetired ? 
            conceptService.findAll(pageable) : 
            conceptService.findActiveConcepts(pageable);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "concepts");
        response.put("page", conceptPage.getNumber());
        response.put("size", conceptPage.getSize());
        response.put("totalElements", conceptPage.getTotalElements());
        response.put("totalPages", conceptPage.getTotalPages());
        response.put("results", conceptPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getConceptById(@PathVariable Integer id) {
        Concept concept = conceptService.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Concept not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "concept");
        response.put("concept", concept);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}/names")
    public ResponseEntity<Map<String, Object>> getConceptNames(
            @PathVariable Integer id,
            @RequestParam(required = false) String locale) {
        Concept concept = conceptService.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Concept not found with id: " + id));
        
        List<ConceptName> names = conceptService.getNames(id, locale);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "conceptNames");
        response.put("conceptId", id);
        response.put("locale", locale);
        response.put("count", names.size());
        response.put("results", names);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}/answers")
    public ResponseEntity<Map<String, Object>> getConceptAnswers(@PathVariable Integer id) {
        Concept concept = conceptService.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Concept not found with id: " + id));
        
        List<ConceptAnswer> answers = conceptService.getAnswers(id);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "conceptAnswers");
        response.put("conceptId", id);
        response.put("count", answers.size());
        response.put("results", answers);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createConcept(@Valid @RequestBody ConceptCreateDTO dto) {
        Concept concept = conceptService.createConcept(
            dto.getDatatypeId(),
            dto.getConceptClassId(),
            dto.getName(),
            dto.getLocale(),
            dto.getCreator()
        );
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "concept");
        response.put("message", "Concept créé avec succès");
        response.put("concept", concept);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/{id}/answers")
    public ResponseEntity<Map<String, Object>> addAnswerToConcept(
            @PathVariable Integer id,
            @Valid @RequestBody ConceptAnswerCreateDTO dto) {
        
        ConceptAnswer answer = conceptService.addAnswer(id, dto.getAnswerConceptId(), dto.getSortWeight());
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "conceptAnswer");
        response.put("message", "Réponse ajoutée au concept");
        response.put("conceptAnswer", answer);
        
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/{id}/names")
    public ResponseEntity<Map<String, Object>> addNameToConcept(
            @PathVariable Integer id,
            @RequestParam String name,
            @RequestParam(required = false, defaultValue = "fr") String locale,
            @RequestParam(required = false, defaultValue = "FULLY_SPECIFIED") String type) {
        
        ConceptName conceptName = conceptService.addName(id, name, locale, type);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "conceptName");
        response.put("message", "Nom ajouté au concept");
        response.put("conceptName", conceptName);
        
        return ResponseEntity.ok(response);
    }
}


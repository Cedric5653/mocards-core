package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.ConceptReferenceMapDTO;
import org.burkina.carnet.sante.entity.*;
import org.burkina.carnet.sante.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * API REST pour la gestion des mappings de concepts
 */
@RestController
@RequestMapping("/api/concepts")
public class ConceptMappingController {
    
    @Autowired
    private ConceptService conceptService;
    
    @Autowired
    private ConceptReferenceMapService conceptReferenceMapService;
    
    @Autowired
    private ConceptMapTypeService conceptMapTypeService;
    
    @Autowired
    private ConceptSourceService conceptSourceService;
    
    /**
     * GET /api/concepts/{conceptId}/mappings
     * Récupère tous les mappings d'un concept
     */
    @GetMapping("/{conceptId}/mappings")
    public ResponseEntity<List<ConceptReferenceMapDTO>> getConceptMappings(
            @PathVariable Integer conceptId) {
        
        List<ConceptReferenceMap> mappings = conceptService.getConceptMappings(conceptId);
        List<ConceptReferenceMapDTO> dtos = mappings.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * POST /api/concepts/{conceptId}/mappings
     * Ajoute un nouveau mapping à un concept
     */
    @PostMapping("/{conceptId}/mappings")
    public ResponseEntity<ConceptReferenceMapDTO> addConceptMapping(
            @PathVariable Integer conceptId,
            @RequestBody ConceptReferenceMapDTO mappingDTO) {
        
        // Valider que le concept existe
        Concept concept = conceptService.findById(conceptId)
                .orElseThrow(() -> new RuntimeException("Concept not found: " + conceptId));
        
        // Valider source et type
        ConceptSource source = conceptSourceService.findById(mappingDTO.getConceptSourceId())
                .orElseThrow(() -> new RuntimeException("ConceptSource not found: " + mappingDTO.getConceptSourceId()));
        
        ConceptMapType mapType = conceptMapTypeService.findById(mappingDTO.getConceptMapTypeId())
                .orElseThrow(() -> new RuntimeException("ConceptMapType not found: " + mappingDTO.getConceptMapTypeId()));
        
        // Créer le mapping
        ConceptReferenceMap mapping = new ConceptReferenceMap(
                concept, 
                source, 
                mapType, 
                mappingDTO.getConceptReferenceTermCode()
        );
        mapping.setConceptReferenceTermName(mappingDTO.getConceptReferenceTermName());
        mapping.setCreator(1); // TODO: Get from security context
        
        ConceptReferenceMap saved = conceptReferenceMapService.save(mapping);
        
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDTO(saved));
    }
    
    /**
     * DELETE /api/concepts/{conceptId}/mappings/{mappingId}
     * Supprime un mapping
     */
    @DeleteMapping("/{conceptId}/mappings/{mappingId}")
    public ResponseEntity<Void> deleteConceptMapping(
            @PathVariable Integer conceptId,
            @PathVariable Integer mappingId) {
        
        // Vérifier que le mapping appartient bien au concept
        ConceptReferenceMap mapping = conceptReferenceMapService.findById(mappingId)
                .orElseThrow(() -> new RuntimeException("Mapping not found: " + mappingId));
        
        if (!mapping.getConcept().getConceptId().equals(conceptId)) {
            return ResponseEntity.badRequest().build();
        }
        
        conceptReferenceMapService.delete(mappingId);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * GET /api/concepts/search/by-mapping
     * Recherche des concepts par code externe
     * Params: source (nom de la source), code (code externe)
     */
    @GetMapping("/search/by-mapping")
    public ResponseEntity<List<Integer>> searchConceptsByExternalCode(
            @RequestParam String source,
            @RequestParam String code) {
        
        List<Concept> concepts = conceptService.findByExternalMapping(source, code);
        List<Integer> conceptIds = concepts.stream()
                .map(Concept::getConceptId)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(conceptIds);
    }
    
    /**
     * GET /api/concepts/search/by-name
     * Recherche des concepts par nom (partiel)
     */
    @GetMapping("/search/by-name")
    public ResponseEntity<List<Integer>> searchConceptsByName(
            @RequestParam String name) {
        
        List<Concept> concepts = conceptService.searchByName(name);
        List<Integer> conceptIds = concepts.stream()
                .map(Concept::getConceptId)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(conceptIds);
    }
    
    // Helper method pour convertir entity → DTO
    private ConceptReferenceMapDTO convertToDTO(ConceptReferenceMap mapping) {
        ConceptReferenceMapDTO dto = new ConceptReferenceMapDTO();
        dto.setConceptMapId(mapping.getConceptMapId());
        dto.setConceptId(mapping.getConcept().getConceptId());
        
        // Nom du concept (premier nom trouvé)
        if (!mapping.getConcept().getNames().isEmpty()) {
            dto.setConceptName(mapping.getConcept().getNames().get(0).getName());
        }
        
        dto.setConceptSourceId(mapping.getConceptSource().getConceptSourceId());
        dto.setConceptSourceName(mapping.getConceptSource().getName());
        dto.setConceptMapTypeId(mapping.getConceptMapType().getConceptMapTypeId());
        dto.setConceptMapTypeName(mapping.getConceptMapType().getName());
        dto.setConceptReferenceTermCode(mapping.getConceptReferenceTermCode());
        dto.setConceptReferenceTermName(mapping.getConceptReferenceTermName());
        dto.setUuid(mapping.getUuid());
        dto.setDateCreated(mapping.getDateCreated());
        
        return dto;
    }
}

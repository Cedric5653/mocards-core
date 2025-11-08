package org.burkina.carnet.sante.controller;

import org.burkina.carnet.sante.dto.ConceptMapTypeDTO;
import org.burkina.carnet.sante.entity.ConceptMapType;
import org.burkina.carnet.sante.service.ConceptMapTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * API REST pour la gestion des types de mapping de concepts
 */
@RestController
@RequestMapping("/api/concept-map-types")
public class ConceptMapTypeController {
    
    @Autowired
    private ConceptMapTypeService conceptMapTypeService;
    
    /**
     * GET /api/concept-map-types
     * Liste tous les types de mapping actifs
     */
    @GetMapping
    public ResponseEntity<List<ConceptMapTypeDTO>> getAllMapTypes(
            @RequestParam(required = false, defaultValue = "false") boolean includeHidden) {
        
        List<ConceptMapType> mapTypes = includeHidden 
                ? conceptMapTypeService.findAllActive()
                : conceptMapTypeService.findAllVisible();
        
        List<ConceptMapTypeDTO> dtos = mapTypes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(dtos);
    }
    
    /**
     * GET /api/concept-map-types/{id}
     * Récupère un type de mapping par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ConceptMapTypeDTO> getMapTypeById(@PathVariable Integer id) {
        ConceptMapType mapType = conceptMapTypeService.findById(id)
                .orElseThrow(() -> new RuntimeException("ConceptMapType not found: " + id));
        
        return ResponseEntity.ok(convertToDTO(mapType));
    }
    
    /**
     * GET /api/concept-map-types/by-name/{name}
     * Récupère un type de mapping par nom
     */
    @GetMapping("/by-name/{name}")
    public ResponseEntity<ConceptMapTypeDTO> getMapTypeByName(@PathVariable String name) {
        ConceptMapType mapType = conceptMapTypeService.findByName(name)
                .orElseThrow(() -> new RuntimeException("ConceptMapType not found: " + name));
        
        return ResponseEntity.ok(convertToDTO(mapType));
    }
    
    /**
     * POST /api/concept-map-types
     * Crée un nouveau type de mapping
     */
    @PostMapping
    public ResponseEntity<ConceptMapTypeDTO> createMapType(
            @RequestBody ConceptMapTypeDTO mapTypeDTO) {
        
        ConceptMapType mapType = new ConceptMapType();
        mapType.setName(mapTypeDTO.getName());
        mapType.setDescription(mapTypeDTO.getDescription());
        mapType.setIsHidden(mapTypeDTO.getIsHidden() != null ? mapTypeDTO.getIsHidden() : false);
        mapType.setCreator(1); // TODO: Get from security context
        
        ConceptMapType saved = conceptMapTypeService.save(mapType);
        
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDTO(saved));
    }
    
    /**
     * PUT /api/concept-map-types/{id}
     * Met à jour un type de mapping
     */
    @PutMapping("/{id}")
    public ResponseEntity<ConceptMapTypeDTO> updateMapType(
            @PathVariable Integer id,
            @RequestBody ConceptMapTypeDTO mapTypeDTO) {
        
        ConceptMapType mapType = conceptMapTypeService.findById(id)
                .orElseThrow(() -> new RuntimeException("ConceptMapType not found: " + id));
        
        mapType.setName(mapTypeDTO.getName());
        mapType.setDescription(mapTypeDTO.getDescription());
        if (mapTypeDTO.getIsHidden() != null) {
            mapType.setIsHidden(mapTypeDTO.getIsHidden());
        }
        
        ConceptMapType updated = conceptMapTypeService.save(mapType);
        
        return ResponseEntity.ok(convertToDTO(updated));
    }
    
    /**
     * DELETE /api/concept-map-types/{id}/retire
     * Retire (soft delete) un type de mapping
     */
    @DeleteMapping("/{id}/retire")
    public ResponseEntity<ConceptMapTypeDTO> retireMapType(
            @PathVariable Integer id,
            @RequestParam String reason) {
        
        ConceptMapType retired = conceptMapTypeService.retire(id, reason);
        
        return ResponseEntity.ok(convertToDTO(retired));
    }
    
    // Helper method pour convertir entity → DTO
    private ConceptMapTypeDTO convertToDTO(ConceptMapType mapType) {
        ConceptMapTypeDTO dto = new ConceptMapTypeDTO();
        dto.setConceptMapTypeId(mapType.getConceptMapTypeId());
        dto.setName(mapType.getName());
        dto.setDescription(mapType.getDescription());
        dto.setIsHidden(mapType.getIsHidden());
        dto.setRetired(mapType.getRetired());
        dto.setRetireReason(mapType.getRetireReason());
        dto.setUuid(mapType.getUuid());
        dto.setDateCreated(mapType.getDateCreated());
        return dto;
    }
}

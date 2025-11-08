package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.dto.DrugCreateDTO;
import org.burkina.carnet.sante.entity.Drug;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.DrugService;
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
 * Controller REST pour les Médicaments
 */
@RestController
@RequestMapping("/api/drugs")
public class DrugController {
    
    @Autowired
    private DrugService drugService;
    
    /**
     * Liste tous les médicaments avec pagination
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllDrugs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Drug> drugPage = drugService.findAll(pageable, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "drugs");
        response.put("page", drugPage.getNumber());
        response.put("size", drugPage.getSize());
        response.put("totalElements", drugPage.getTotalElements());
        response.put("totalPages", drugPage.getTotalPages());
        response.put("results", drugPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient un médicament par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getDrugById(@PathVariable Integer id) {
        Drug drug = drugService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "drug");
        response.put("id", id);
        response.put("drug", drug);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient un médicament par nom
     */
    @GetMapping("/name/{name}")
    public ResponseEntity<Map<String, Object>> getDrugByName(@PathVariable String name) {
        Drug drug = drugService.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Drug not found with name: " + name));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "drug");
        response.put("name", name);
        response.put("drug", drug);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Recherche de médicaments par nom
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchDrugs(@RequestParam String name,
                                                           @RequestParam(defaultValue = "false") boolean includeRetired) {
        List<Drug> drugs = drugService.searchByName(name, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "drugs");
        response.put("search", name);
        response.put("count", drugs.size());
        response.put("results", drugs);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les médicaments combinés ou simples
     */
    @GetMapping("/combination/{combination}")
    public ResponseEntity<Map<String, Object>> getDrugsByCombination(
            @PathVariable Boolean combination,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Drug> drugPage = drugService.findByCombination(combination, pageable, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "drugs");
        response.put("combination", combination);
        response.put("page", drugPage.getNumber());
        response.put("size", drugPage.getSize());
        response.put("totalElements", drugPage.getTotalElements());
        response.put("totalPages", drugPage.getTotalPages());
        response.put("results", drugPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les médicaments d'un concept
     */
    @GetMapping("/concept/{conceptId}")
    public ResponseEntity<Map<String, Object>> getDrugsByConcept(
            @PathVariable Integer conceptId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Drug> drugPage = drugService.findByConceptId(conceptId, pageable, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "drugs");
        response.put("conceptId", conceptId);
        response.put("page", drugPage.getNumber());
        response.put("size", drugPage.getSize());
        response.put("totalElements", drugPage.getTotalElements());
        response.put("totalPages", drugPage.getTotalPages());
        response.put("results", drugPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Crée un nouveau médicament
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createDrug(@Valid @RequestBody DrugCreateDTO dto) {
        Drug drug = drugService.createDrug(dto);
        
        ApiResponse response = ApiResponse.success("drug", "/api/drugs");
        response.addData("message", "Médicament créé avec succès");
        response.addData("drug", drug);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Retire un médicament
     */
    @PutMapping("/{id}/retire")
    public ResponseEntity<Map<String, Object>> retireDrug(
            @PathVariable Integer id,
            @RequestParam Integer retiredBy,
            @RequestParam String reason) {
        
        drugService.retireDrug(id, retiredBy, reason);
        
        ApiResponse response = ApiResponse.success("drug", "/api/drugs");
        response.addData("message", "Médicament retiré avec succès");
        response.addData("drugId", id);
        
        return ResponseEntity.ok(response.getData());
    }
}


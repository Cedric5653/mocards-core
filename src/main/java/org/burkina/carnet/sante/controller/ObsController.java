package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.dto.ObsCreateDTO;
import org.burkina.carnet.sante.entity.Obs;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.ObsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller REST pour les Observations médicales
 */
@RestController
@RequestMapping("/api/obs")
public class ObsController {
    
    @Autowired
    private ObsService obsService;
    
    /**
     * Liste toutes les observations avec pagination
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllObs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Obs> obsPage = obsService.findAll(pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "obs");
        response.put("page", obsPage.getNumber());
        response.put("size", obsPage.getSize());
        response.put("totalElements", obsPage.getTotalElements());
        response.put("totalPages", obsPage.getTotalPages());
        response.put("results", obsPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient une observation par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getObsById(@PathVariable Integer id) {
        Obs obs = obsService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Obs not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "obs");
        response.put("id", id);
        response.put("obs", obs);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les observations d'une personne
     */
    @GetMapping("/person/{personId}")
    public ResponseEntity<Map<String, Object>> getObsByPerson(
            @PathVariable Integer personId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Obs> obsPage = obsService.findByPersonId(personId, pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "obs");
        response.put("personId", personId);
        response.put("page", obsPage.getNumber());
        response.put("size", obsPage.getSize());
        response.put("totalElements", obsPage.getTotalElements());
        response.put("totalPages", obsPage.getTotalPages());
        response.put("results", obsPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les observations d'un concept
     */
    @GetMapping("/concept/{conceptId}")
    public ResponseEntity<Map<String, Object>> getObsByConcept(
            @PathVariable Integer conceptId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Obs> obsPage = obsService.findByConceptId(conceptId, pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "obs");
        response.put("conceptId", conceptId);
        response.put("page", obsPage.getNumber());
        response.put("size", obsPage.getSize());
        response.put("totalElements", obsPage.getTotalElements());
        response.put("totalPages", obsPage.getTotalPages());
        response.put("results", obsPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les observations d'un encounter
     */
    @GetMapping("/encounter/{encounterId}")
    public ResponseEntity<Map<String, Object>> getObsByEncounter(@PathVariable Integer encounterId) {
        List<Obs> obsList = obsService.findByEncounterId(encounterId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "obs");
        response.put("encounterId", encounterId);
        response.put("count", obsList.size());
        response.put("results", obsList);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les membres d'un groupe d'observations
     */
    @GetMapping("/group/{obsGroupId}")
    public ResponseEntity<Map<String, Object>> getGroupMembers(@PathVariable Integer obsGroupId) {
        List<Obs> members = obsService.findGroupMembers(obsGroupId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "obs");
        response.put("obsGroupId", obsGroupId);
        response.put("count", members.size());
        response.put("results", members);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Crée une nouvelle observation
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createObs(@Valid @RequestBody ObsCreateDTO dto) {
        Obs obs = obsService.createObs(dto);
        
        ApiResponse response = ApiResponse.success("obs", "/api/obs");
        response.addData("message", "Observation créée avec succès");
        response.addData("obs", obs);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Annule une observation
     */
    @PutMapping("/{id}/void")
    public ResponseEntity<Map<String, Object>> voidObs(
            @PathVariable Integer id,
            @RequestParam Integer voidedBy,
            @RequestParam String reason) {
        
        obsService.voidObs(id, voidedBy, reason);
        
        ApiResponse response = ApiResponse.success("obs", "/api/obs");
        response.addData("message", "Observation annulée avec succès");
        response.addData("obsId", id);
        
        return ResponseEntity.ok(response.getData());
    }
}


package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.AllergyCreateDTO;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.entity.Allergy;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.AllergyService;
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
 * Controller REST pour les Allergies
 */
@RestController
@RequestMapping("/api/allergies")
public class AllergyController {
    
    @Autowired
    private AllergyService allergyService;
    
    /**
     * Liste toutes les allergies avec pagination
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllAllergies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Allergy> allergyPage = allergyService.findAll(pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "allergies");
        response.put("page", allergyPage.getNumber());
        response.put("size", allergyPage.getSize());
        response.put("totalElements", allergyPage.getTotalElements());
        response.put("totalPages", allergyPage.getTotalPages());
        response.put("results", allergyPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient une allergie par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAllergyById(@PathVariable Integer id) {
        Allergy allergy = allergyService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Allergy not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "allergy");
        response.put("id", id);
        response.put("allergy", allergy);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les allergies d'un patient
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getAllergiesByPatient(
            @PathVariable Integer patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeVoided) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Allergy> allergyPage = allergyService.findByPatientId(patientId, pageable, includeVoided);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "allergies");
        response.put("patientId", patientId);
        response.put("page", allergyPage.getNumber());
        response.put("size", allergyPage.getSize());
        response.put("totalElements", allergyPage.getTotalElements());
        response.put("totalPages", allergyPage.getTotalPages());
        response.put("results", allergyPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les allergies actives d'un patient
     */
    @GetMapping("/patient/{patientId}/active")
    public ResponseEntity<Map<String, Object>> getActiveAllergiesByPatient(@PathVariable Integer patientId) {
        List<Allergy> allergies = allergyService.findByPatientId(patientId, false);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "allergies");
        response.put("patientId", patientId);
        response.put("active", true);
        response.put("count", allergies.size());
        response.put("results", allergies);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Crée une nouvelle allergie
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createAllergy(@Valid @RequestBody AllergyCreateDTO dto) {
        Allergy allergy = allergyService.createAllergy(dto);
        
        ApiResponse response = ApiResponse.success("allergy", "/api/allergies");
        response.addData("message", "Allergie créée avec succès");
        response.addData("allergy", allergy);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Annule une allergie
     */
    @PutMapping("/{id}/void")
    public ResponseEntity<Map<String, Object>> voidAllergy(
            @PathVariable Integer id,
            @RequestParam Integer voidedBy,
            @RequestParam String reason) {
        
        allergyService.voidAllergy(id, voidedBy, reason);
        
        ApiResponse response = ApiResponse.success("allergy", "/api/allergies");
        response.addData("message", "Allergie annulée avec succès");
        response.addData("allergyId", id);
        
        return ResponseEntity.ok(response.getData());
    }
}


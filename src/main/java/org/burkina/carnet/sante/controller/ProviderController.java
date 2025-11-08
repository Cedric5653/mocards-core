package org.burkina.carnet.sante.controller;

import jakarta.validation.Valid;
import org.burkina.carnet.sante.dto.ApiResponse;
import org.burkina.carnet.sante.dto.ProviderCreateDTO;
import org.burkina.carnet.sante.entity.Provider;
import org.burkina.carnet.sante.exception.ResourceNotFoundException;
import org.burkina.carnet.sante.service.ProviderService;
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
 * Controller REST pour les Prescripteurs/Médecins
 */
@RestController
@RequestMapping("/api/providers")
public class ProviderController {
    
    @Autowired
    private ProviderService providerService;
    
    /**
     * Liste tous les prescripteurs avec pagination
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllProviders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Provider> providerPage = providerService.findAll(pageable, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "providers");
        response.put("page", providerPage.getNumber());
        response.put("size", providerPage.getSize());
        response.put("totalElements", providerPage.getTotalElements());
        response.put("totalPages", providerPage.getTotalPages());
        response.put("results", providerPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient un prescripteur par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProviderById(@PathVariable Integer id) {
        Provider provider = providerService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with id: " + id));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "provider");
        response.put("id", id);
        response.put("provider", provider);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtient un prescripteur par identifiant
     */
    @GetMapping("/identifier/{identifier}")
    public ResponseEntity<Map<String, Object>> getProviderByIdentifier(@PathVariable String identifier) {
        Provider provider = providerService.findByIdentifier(identifier)
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with identifier: " + identifier));
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "provider");
        response.put("identifier", identifier);
        response.put("provider", provider);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les prescripteurs d'un rôle
     */
    @GetMapping("/role/{roleId}")
    public ResponseEntity<Map<String, Object>> getProvidersByRole(
            @PathVariable Integer roleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Provider> providerPage = providerService.findByRoleId(roleId, pageable, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "providers");
        response.put("roleId", roleId);
        response.put("page", providerPage.getNumber());
        response.put("size", providerPage.getSize());
        response.put("totalElements", providerPage.getTotalElements());
        response.put("totalPages", providerPage.getTotalPages());
        response.put("results", providerPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les prescripteurs d'une spécialité
     */
    @GetMapping("/speciality/{specialityId}")
    public ResponseEntity<Map<String, Object>> getProvidersBySpeciality(
            @PathVariable Integer specialityId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "false") boolean includeRetired) {
        
        Pageable pageable = sortBy != null ?
                PageRequest.of(page, size, Sort.by(sortBy)) :
                PageRequest.of(page, size);
        
        Page<Provider> providerPage = providerService.findBySpecialityId(specialityId, pageable, includeRetired);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "providers");
        response.put("specialityId", specialityId);
        response.put("page", providerPage.getNumber());
        response.put("size", providerPage.getSize());
        response.put("totalElements", providerPage.getTotalElements());
        response.put("totalPages", providerPage.getTotalPages());
        response.put("results", providerPage.getContent());
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Liste les prescripteurs d'une personne
     */
    @GetMapping("/person/{personId}")
    public ResponseEntity<Map<String, Object>> getProvidersByPerson(@PathVariable Integer personId) {
        List<Provider> providers = providerService.findByPersonId(personId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("resource", "providers");
        response.put("personId", personId);
        response.put("count", providers.size());
        response.put("results", providers);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Crée un nouveau prescripteur
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createProvider(@Valid @RequestBody ProviderCreateDTO dto) {
        Provider provider = providerService.createProvider(dto);
        
        ApiResponse response = ApiResponse.success("provider", "/api/providers");
        response.addData("message", "Prescripteur créé avec succès");
        response.addData("provider", provider);
        
        return ResponseEntity.ok(response.getData());
    }
    
    /**
     * Retire un prescripteur
     */
    @PutMapping("/{id}/retire")
    public ResponseEntity<Map<String, Object>> retireProvider(
            @PathVariable Integer id,
            @RequestParam Integer retiredBy,
            @RequestParam String reason) {
        
        providerService.retireProvider(id, retiredBy, reason);
        
        ApiResponse response = ApiResponse.success("provider", "/api/providers");
        response.addData("message", "Prescripteur retiré avec succès");
        response.addData("providerId", id);
        
        return ResponseEntity.ok(response.getData());
    }
}

